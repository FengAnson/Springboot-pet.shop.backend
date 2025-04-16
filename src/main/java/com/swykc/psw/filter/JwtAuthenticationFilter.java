package com.swykc.psw.filter;

import com.swykc.psw.entity.User;
import com.swykc.psw.handler.AuthenticationErrorHandler;
import com.swykc.psw.repositories.UserRepository;
import com.swykc.psw.util.TokenUtil;
import io.netty.util.internal.StringUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Map;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final UserRepository userRepository;

    private final AuthenticationErrorHandler authenticationErrorHandler;

    private static final Set<String> EXCLUDED_PATHS = Set.of(
            "/api/v1/auth/adminLogin",
            "/api/v1/auth/userLogin",
            "/api/v1/auth/register",
            "/api/v1/key/rsaPublicKey",
            "/api/v1/chat/chatClient"
    );

    @Override
    protected void doFilterInternal(HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull FilterChain filterChain)
            throws ServletException, IOException {
        if (EXCLUDED_PATHS.contains(request.getRequestURI())) {
            filterChain.doFilter(request, response);
            return;
        }
        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String username;
        if (StringUtil.isNullOrEmpty(authHeader) || !StringUtils.startsWith(authHeader, "Bearer ")) {
            authenticationErrorHandler.handleAuthenticationError(response, HttpServletResponse.SC_UNAUTHORIZED, "401", "令牌缺失或开头不是 'Bearer'");
            return;
        }
        jwt = authHeader.substring(7);
        Map<String, Object> claims;

        try { claims = TokenUtil.verifyToken(jwt);  // 解析JWT
        } catch (Exception e) {
            authenticationErrorHandler.handleAuthenticationError(response, HttpServletResponse.SC_UNAUTHORIZED, "401", "令牌格式无效");
            return;
        }

        username = claims.get("username").toString();
        if (!StringUtil.isNullOrEmpty(username) && SecurityContextHolder.getContext().getAuthentication() == null) {
            User dbUser = userRepository.findByUserName(username);
            SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
            UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(
                    dbUser, null, dbUser.getAuthorities()
            );
            token.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            securityContext.setAuthentication(token);
            SecurityContextHolder.setContext(securityContext);
        }

        filterChain.doFilter(request, response);

    }
}
