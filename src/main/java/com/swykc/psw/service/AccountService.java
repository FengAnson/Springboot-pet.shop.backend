package com.swykc.psw.service;

import cn.hutool.core.lang.Snowflake;
import com.swykc.psw.entity.Role;
import com.swykc.psw.entity.User;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.repositories.RoleRepository;
import com.swykc.psw.repositories.UserRepository;
import com.swykc.psw.util.RSAUtil;
import com.swykc.psw.util.TokenUtil;
import lombok.SneakyThrows;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetailsService;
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
        return userRepository::findByUsername;
    }

    @SneakyThrows
    public String generateAdminToken(User user) {
        Optional.ofNullable(user.getPassword())
                .map(password -> {try { return RSAUtil.decrypt(password); } catch (Exception e) { throw new ConditionException("RSA解密失败"); }})
                .map(username -> Optional.ofNullable(userRepository.findByUserName(user.getUsername())).orElseThrow(() -> new ConditionException("用户不存在")))
                .map(dbUser -> Optional.ofNullable(userRepository.findByUserName(user.getUsername()))
                        .map(auth -> auth.getRole().getRole().equals(Role.Type.ROLE_ADMIN.getValue()))
                        .filter(isAdmin -> isAdmin)
                        .orElseThrow(() -> new ConditionException("403", "权限不足")))
                .map(u -> {
                    try { return authenticationManager.authenticate( new UsernamePasswordAuthenticationToken(user.getUsername(), RSAUtil.decrypt(user.getPassword())));
                    } catch (Exception e) { throw new ConditionException("用户名或密码错误"); }
                });
        User dbUser = userRepository.findByUserName(user.getUsername());
        return TokenUtil.generateToken(Map.of(
                "username", dbUser.getUsername()
        ));
    }

    @SneakyThrows
    public String generateUserToken(User user) {
        Optional.ofNullable(user.getPassword())
                .map(password -> {try { return RSAUtil.decrypt(password); } catch (Exception e) { throw new ConditionException("RSA解密失败"); }})
                .map(username -> Optional.ofNullable(userRepository.findByUserName(user.getUsername())).orElseThrow(() -> new ConditionException("用户不存在")))
                .map(dbUser -> Optional.ofNullable(userRepository.findByUserName(user.getUsername()))
                        .map(auth -> auth.getRole().getRole().equals(Role.Type.ROLE_USER.getValue()))
                        .filter(isAdmin -> isAdmin)
                        .orElseThrow(() -> new ConditionException("403", "权限不足")))
                .map(u -> {
                    try { return authenticationManager.authenticate( new UsernamePasswordAuthenticationToken(user.getUsername(), RSAUtil.decrypt(user.getPassword())));
                    } catch (Exception e) { throw new ConditionException("用户名或密码错误"); }
                });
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
        u.setAge(18);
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
