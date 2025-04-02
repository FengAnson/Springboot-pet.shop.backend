package com.swykc.psw;

import com.swykc.psw.entity.Role;
import com.swykc.psw.entity.User;
import com.swykc.psw.repositories.RoleRepository;
import com.swykc.psw.repositories.UserRepository;
import cn.hutool.core.lang.Snowflake;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

@SpringBootApplication
public class PswApplication implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private Snowflake snowflake;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public static void main(String[] args) {
        SpringApplication.run(PswApplication.class, args);
    }

    @Override
    public void run(String... args) {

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
            u.setSex("male");
            u.setAge(18);
            u.setPhone("18867102143");
            u.setEmail("admin@admin.com");
            u.setAvatar("/user/admin.png");
            u.setRole(adminRole);
            return userRepository.save(u);
        });
    }
}
