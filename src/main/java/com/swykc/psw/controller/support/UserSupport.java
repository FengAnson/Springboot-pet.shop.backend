package com.swykc.psw.controller.support;

import com.swykc.psw.entity.User;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserSupport {

    public Authentication getCurrentAuthentication() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Optional.ofNullable(authentication)
                .orElseThrow(() -> new IllegalStateException("当前无有效的安全上下文"));
        return authentication;
    }


    public User getCurrentUser() {
        Object principal = getCurrentAuthentication().getPrincipal();
        Optional.ofNullable(principal)
                .filter(p -> p instanceof User)
                .orElseThrow(() -> new IllegalStateException("认证主体不是User类型"));
        return (User) principal;
    }


    public Long getCurrentUserId() {
        return getCurrentUser().getUserId();
    }


    public String getCurrentUsername() {
        return getCurrentUser().getUsername();
    }


    public User getCurrentUserOrNull() {
        try {
            return getCurrentUser();
        } catch (IllegalStateException e) {
            return null;
        }
    }


    public boolean hasRole(String role) {
        try {
            return getCurrentUser().getAuthorities().stream()
                    .anyMatch(g -> g.getAuthority().equals("ROLE_" + role));
        } catch (Exception e) {
            return false;
        }
    }
}