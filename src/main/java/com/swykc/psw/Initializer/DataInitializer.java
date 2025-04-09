package com.swykc.psw.Initializer;

import com.swykc.psw.entity.Role;
import com.swykc.psw.entity.User;
import com.swykc.psw.repositories.RoleRepository;
import com.swykc.psw.repositories.UserRepository;
import cn.hutool.core.lang.Snowflake;
import com.swykc.psw.util.RSAUtil;
import lombok.extern.slf4j.Slf4j;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.NoSuchAlgorithmException;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class DataInitializer {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final Snowflake snowflake;

    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    public void initialize() throws NoSuchAlgorithmException {

        // initializeRSA();

        initializeRole();

        initializeAdmin();

    }

    private void initializeRSA() throws NoSuchAlgorithmException {
        RSAUtil.RSAKey rsaKey = RSAUtil.generateKeyPair();
        RSAUtil.setPublicKey(rsaKey.getPublicKeyString());
        RSAUtil.setPrivateKey(rsaKey.getPrivateKeyString());
        log.info("RSA公钥已成功创建: {}", rsaKey.getPublicKeyString().substring(0, 30) + "..." );
        log.info("RSA私钥已成功创建: {}", rsaKey.getPrivateKeyString().substring(0, 30) + "..." );

    }

    private void initializeRole() {

        Optional.ofNullable(roleRepository.findByRole(Role.Type.ROLE_ADMIN.getValue())).orElseGet(() -> {
            Role newRole = new Role();
            newRole.setRoleId(snowflake.nextId());
            newRole.setRole(Role.Type.ROLE_ADMIN.getValue());
            log.info("已创建 Admin 角色：[ID: {}, 角色: {}]", newRole.getRoleId(), newRole.getRole());
            return roleRepository.save(newRole);
        });

        Optional.ofNullable(roleRepository.findByRole(Role.Type.ROLE_USER.getValue())).orElseGet(() -> {
            Role newRole = new Role();
            newRole.setRoleId(snowflake.nextId());
            newRole.setRole(Role.Type.ROLE_USER.getValue());
            log.info("已创建 User 角色：[ID: {}, 角色: {}]", newRole.getRoleId(), newRole.getRole());
            return roleRepository.save(newRole);
        });

    }

    private void initializeAdmin() {
        Optional.ofNullable(userRepository.findByUserName("admin")).orElseGet(() -> {
            User newUser = new User();
            newUser.setUserId(snowflake.nextId());
            newUser.setUsername("admin");
            newUser.setPassword(passwordEncoder.encode("admin123"));
            newUser.setSex("男");
            newUser.setAge(18);
            newUser.setPhone("18867102143");
            newUser.setEmail("admin@gmail.com");
            newUser.setAvatar("https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img00.png");
            newUser.setRole(roleRepository.findByRole(Role.Type.ROLE_ADMIN.getValue()));
            log.info("已创建管理员用户：[ID: {}, 用户名: {}]", newUser.getUserId(), newUser.getUsername());
            return userRepository.save(newUser);
        });
    }

}
