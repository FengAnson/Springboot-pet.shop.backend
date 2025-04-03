package com.swykc.psw.service;

import cn.hutool.core.lang.Snowflake;
import com.swykc.psw.entity.Role;
import com.swykc.psw.entity.User;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.repositories.RoleRepository;
import com.swykc.psw.repositories.UserRepository;
import com.swykc.psw.util.RSAUtil;
import com.swykc.psw.util.TokenUtil;
import lombok.AllArgsConstructor;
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

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final Snowflake snowflake;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    public AccountService(UserRepository userRepository, Snowflake snowflake, RoleRepository roleRepository, @Lazy PasswordEncoder passwordEncoder, @Lazy AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.snowflake = snowflake;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    public UserDetailsService userDetailsService() {
        return new UserDetailsService() {
            @Override
            public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
                return userRepository.findByUsername(username);
            }
        };
    }

    public String generateToken(User user) throws Exception {
        Optional.ofNullable(authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(user.getUsername(), RSAUtil.decrypt(user.getPassword()))))
                .orElseThrow(() -> new ConditionException("用户名或密码错误"));
        User dbUser = userRepository.findByUserName(user.getUsername());
        return TokenUtil.generateToken(Map.of(
                "username", dbUser.getUsername()
        ));
    }

    public User register(User user) {
        Optional.ofNullable(userRepository.findByUserName(user.getUsername()))
                .ifPresent(u -> { throw new ConditionException("当前账户已存在");});
        Optional.ofNullable(user.getPassword())
                .map(password -> { try { return RSAUtil.decrypt(password);} catch (Exception e) { throw new ConditionException("密码解密失败");}})
                .map(passwordEncoder::encode)
                .ifPresent(user::setPassword);
        User u = new User();
        u.setUserId(snowflake.nextId());
        u.setUsername(user.getUsername());
        u.setPassword(user.getPassword());
        u.setSex("");
        u.setAge(0);
        u.setPhone("");
        u.setEmail("");
        u.setAvatar("");
        Role role = new Role();
        role.setRoleId(roleRepository.findByRole("ROLE_USER").getRoleId());
        role.setRole(Role.Type.ROLE_USER.getValue());
        u.setRole(role);
        userRepository.save(u);
        return u;
    }
}
