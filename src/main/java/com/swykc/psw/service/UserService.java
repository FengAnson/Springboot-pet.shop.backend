package com.swykc.psw.service;

import cn.hutool.core.lang.Snowflake;
import com.swykc.psw.entity.Role;
import com.swykc.psw.entity.User;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.repositories.RoleRepository;
import com.swykc.psw.repositories.UserRepository;
import com.swykc.psw.storage.S3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    @Lazy
    private PasswordEncoder passwordEncoder;

    @Autowired
    private Snowflake snowflake;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private S3Service s3Service;

    public User createUser(User user) {
        Optional.ofNullable(userRepository.findByUserName(user.getUsername()))
                .ifPresent(u -> { throw new ConditionException("当前账户已存在");});

        User u = new User();
        u.setId(snowflake.nextId());
        u.setUsername(user.getUsername());
        u.setPassword(passwordEncoder.encode("123456"));
        u.setSex(user.getSex());
        u.setAge(user.getAge());
        u.setPhone(user.getPhone());
        u.setAvatar("");
        u.setEmail(user.getEmail());
        Role r = new Role();
        r.setRoleId(roleRepository.findByRole("ROLE_USER").getRoleId());
        r.setRole(Role.Type.ROLE_USER.getValue());
        u.setRole(r);
        userRepository.save(u);
        return u;
    }

    public User uploadUserAvatar(Long id, MultipartFile file) throws Exception {
        Optional.ofNullable(file)
                .filter(f -> !f.isEmpty())
                .orElseThrow(() -> new RuntimeException("上传文件不能为空"));
        User u = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        u.setAvatar(s3Service.uploadFile(file, ""));
        userRepository.save(u);
        return u;
    }

    public User updateUser(Long id, User user) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("账户不存在"));
        Optional.ofNullable(userRepository.findByUserName(user.getUsername()))
                .ifPresent(uu -> { throw new ConditionException("当前账户已存在");});
        u.setUsername(user.getUsername());
        u.setSex(user.getSex());
        u.setAge(user.getAge());
        u.setPhone(user.getPhone());
        u.setEmail(user.getEmail());
        userRepository.save(u);
        return u;
    }
}
