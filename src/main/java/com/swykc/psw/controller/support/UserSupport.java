package com.swykc.psw.controller.support;

import com.swykc.psw.entity.User;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class UserSupport {

    /**
     * 获取当前认证信息
     * @throws IllegalStateException 如果安全上下文不可用
     */
    public Authentication getCurrentAuthentication() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            throw new IllegalStateException("当前无有效的安全上下文");
        }
        return authentication;
    }

    /**
     * 获取当前登录的完整User对象
     * @throws IllegalStateException 如果用户未认证或不是User类型
     */
    public User getCurrentUser() {
        Object principal = getCurrentAuthentication().getPrincipal();
        if (!(principal instanceof User)) {
            throw new IllegalStateException("认证主体不是User类型");
        }
        return (User) principal;
    }

    /**
     * 获取当前用户ID
     * @throws IllegalStateException 如果无法获取用户ID
     */
    public Long getCurrentUserId() {
        return getCurrentUser().getUserId();
    }

    /**
     * 获取当前用户名
     */
    public String getCurrentUsername() {
        return getCurrentUser().getUsername();
    }

    /**
     * 安全获取当前用户（允许未认证情况）
     */
    public User getCurrentUserOrNull() {
        try {
            return getCurrentUser();
        } catch (IllegalStateException e) {
            return null;
        }
    }

    /**
     * 检查当前用户是否有指定角色
     */
    public boolean hasRole(String role) {
        try {
            return getCurrentUser().getAuthorities().stream()
                    .anyMatch(g -> g.getAuthority().equals("ROLE_" + role));
        } catch (Exception e) {
            return false;
        }
    }
}