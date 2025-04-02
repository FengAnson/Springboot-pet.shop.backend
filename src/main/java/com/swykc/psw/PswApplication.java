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
    public void run(String... args) throws Exception {
        // 检查并创建必要的角色
        Role adminRole = roleRepository.findByRole("ROLE_ADMIN");
        Role userRole = roleRepository.findByRole("ROLE_USER");

        if (adminRole == null) {
            adminRole = new Role();
            adminRole.setId(snowflake.nextId());
            adminRole.setRole("ROLE_ADMIN");
            adminRole = roleRepository.save(adminRole);
        }

        if (userRole == null) {
            userRole = new Role();
            userRole.setId(snowflake.nextId());
            userRole.setRole("ROLE_USER");
            userRole = roleRepository.save(userRole);
        }

        // 检查并创建管理员账户
        User adminAccount = userRepository.findByUserName("admin");
        if (adminAccount == null) {
            User u = new User();
            u.setId(snowflake.nextId());
            u.setUsername("admin");
            u.setPassword(passwordEncoder.encode("admin")); // 直接使用明文密码进行加密
            u.setSex("male");
            u.setAge(18);
            u.setPhone("18867102143");
            u.setEmail("admin@admin.com");
            u.setAvatar("/user/admin.png");
            u.setRole(adminRole);
            userRepository.save(u);
        }
    }
}
