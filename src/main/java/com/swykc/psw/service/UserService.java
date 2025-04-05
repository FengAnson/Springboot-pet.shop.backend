package com.swykc.psw.service;

import cn.hutool.core.lang.Snowflake;
import com.swykc.psw.constant.S3Constants;
import com.swykc.psw.entity.Role;
import com.swykc.psw.entity.User;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.repositories.RoleRepository;
import com.swykc.psw.repositories.UserRepository;
import com.swykc.psw.storage.S3Service;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final Snowflake snowflake;

    private final S3Service s3Service;

    @Lazy
    private final PasswordEncoder passwordEncoder;

    public User createUser(User user) {
        Optional.ofNullable(userRepository.findByUserName(user.getUsername()))
                .ifPresent(u -> { throw new ConditionException("当前账户已存在");});

        User newUser = new User();
        newUser.setUserId(snowflake.nextId());
        newUser.setUsername(user.getUsername());
        newUser.setPassword(passwordEncoder.encode("123456"));
        newUser.setSex(user.getSex());
        newUser.setAge(user.getAge());
        newUser.setPhone(user.getPhone());
        newUser.setAvatar("");
        newUser.setEmail(user.getEmail());
        newUser.setRole(roleRepository.findByRole(Role.Type.ROLE_USER.getValue()));
        userRepository.save(newUser);
        return newUser;
    }

    public User updateUser(Long id, User user) {
        User dbUser = userRepository.findById(id)
                .orElseThrow(() -> new ConditionException("账户不存在"));
        Optional.ofNullable(userRepository.findByUserName(user.getUsername()))
                .ifPresent(u -> { throw new ConditionException("当前账户已存在");});
        dbUser.setUsername(user.getUsername());
        dbUser.setSex(user.getSex());
        dbUser.setAge(user.getAge());
        dbUser.setPhone(user.getPhone());
        dbUser.setEmail(user.getEmail());
        userRepository.save(dbUser);
        return dbUser;
    }

    @SneakyThrows
    public User uploadUserAvatar(Long id, MultipartFile file) {
        Optional.ofNullable(file)
                .filter(f -> !f.isEmpty())
                .orElseThrow(() -> new ConditionException("上传文件不能为空"));
        User dbUser = userRepository.findById(id)
                .orElseThrow(() -> new ConditionException("用户不存在"));
        dbUser.setAvatar(s3Service.uploadFile(file, S3Constants.USERS_IMAGE_PATH));
        userRepository.save(dbUser);
        return dbUser;
    }
}
