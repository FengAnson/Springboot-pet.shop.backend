package com.swykc.psw.Initializer;

import com.swykc.psw.entity.Role;
import com.swykc.psw.entity.User;
import com.swykc.psw.repositories.RoleRepository;
import com.swykc.psw.repositories.UserRepository;
import cn.hutool.core.lang.Snowflake;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DataInitializer {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final Snowflake snowflake;

    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    public void initialize() {

        Role adminRole = Optional.ofNullable(roleRepository.findByRole(Role.Type.ROLE_ADMIN.getValue())).orElseGet(() -> {
            Role r = new Role();
            r.setRoleId(snowflake.nextId());
            r.setRole(Role.Type.ROLE_ADMIN.getValue());
            return roleRepository.save(r);
        });

        Optional.ofNullable(roleRepository.findByRole(Role.Type.ROLE_USER.getValue())).orElseGet(() -> {
            Role r = new Role();
            r.setRoleId(snowflake.nextId());
            r.setRole(Role.Type.ROLE_USER.getValue());
            return roleRepository.save(r);
        });

        Optional.ofNullable(userRepository.findByUserName("admin")).orElseGet(() -> {
            User u = new User();
            u.setId(snowflake.nextId());
            u.setUsername("admin");
            u.setPassword(passwordEncoder.encode("admin"));
            u.setSex("男");
            u.setAge(18);
            u.setPhone("18867102143");
            u.setEmail("admin@gmail.com");
            u.setAvatar("https://psw.sanwenyukaochi.cloudns.org/UserAvatars/avatar_img00.png");
            u.setRole(adminRole);
            return userRepository.save(u);
        });
    }
}
