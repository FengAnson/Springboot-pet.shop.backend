package com.swykc.psw.service;

import cn.hutool.core.lang.Snowflake;
import com.swykc.psw.entity.Role;
import com.swykc.psw.entity.User;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.repositories.UserRepository;
import com.swykc.psw.util.RSAUtil;
import com.swykc.psw.util.TokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private Snowflake snowflake;

    @Autowired
    @Lazy
    private PasswordEncoder passwordEncoder;

    @Autowired
    @Lazy
    private AuthenticationManager authenticationManager;

    public UserDetailsService userDetailsService() {
        return new UserDetailsService() {
            //TODO: Add tenant id with username as unique key if need it in the future
            @Override
            public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
                return userRepository.findByUsername(username);
            }
        };
    }

    public String generateToken(User user) throws Exception {
        Optional.ofNullable(authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                user.getUsername(),
                                RSAUtil.decrypt(user.getPassword()))))
                .orElseThrow(() -> new ConditionException("Invalid username or password"));

        User dbUser = userRepository.findByUserName(user.getUsername());
        return TokenUtil.generateToken(Map.of(
                "username", dbUser.getUsername()
        ));
    }

    public User register(User user) {
        User dbUser = userRepository.findByUserName(user.getUsername());
        Optional.ofNullable(dbUser)
                .ifPresent(u -> { throw new ConditionException("The current user already exists!"); });
        Optional.ofNullable(user.getPassword())
                .map(password -> {
                    try { return RSAUtil.decrypt(password);
                    } catch (Exception e) { throw new ConditionException("Password decryption failed");}
                })
                .map(passwordEncoder::encode)
                .ifPresent(user::setPassword);
        User u = new User();
        u.setId(snowflake.nextId());
        u.setUsername(user.getUsername());
        u.setPassword(user.getPassword());
        u.setSex("male");
        u.setAge(18);
        u.setPhone("188");
        u.setEmail("email@email.com");
        u.setAvatar("/user/avatar.png");
        Role role = new Role();
        role.setId(snowflake.nextId());
        role.setRole("ROLE_USER");
        u.setRole(role);
        userRepository.save(u);
        return u;
    }
}
