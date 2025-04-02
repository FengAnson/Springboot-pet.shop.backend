package com.swykc.psw.filter;

import com.swykc.psw.handler.AuthenticationErrorHandler;
import com.swykc.psw.service.AccountService;
import com.swykc.psw.util.TokenUtil;
import io.netty.util.internal.StringUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Map;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private AccountService accountService;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private AuthenticationErrorHandler authenticationErrorHandler;

    // 登录和注册时跳过Redis检测
    private static final Set<String> EXCLUDED_PATHS = Set.of(
            "/api/v1/users/userLogin",
            "/api/v1/users/userRegister",
            "/api/v1/key/rsaPublicKey"
    );

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        if (EXCLUDED_PATHS.contains(request.getRequestURI())) {
            filterChain.doFilter(request, response);
            return;
        }
        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String username;
        if (StringUtil.isNullOrEmpty(authHeader) || !StringUtils.startsWith(authHeader, "Bearer ")) {
            authenticationErrorHandler.handleAuthenticationError(response, HttpServletResponse.SC_UNAUTHORIZED, "401", "Token is missing or does not start with 'Bearer'");
            return;
        }
        jwt = authHeader.substring(7);
        Map<String, Object> claims;

        try { claims = TokenUtil.verifyToken(jwt);  // 解析JWT
        } catch (Exception e) {
            authenticationErrorHandler.handleAuthenticationError(response, HttpServletResponse.SC_UNAUTHORIZED, "401", "Invalid token format.");
            return;}

        username = claims.get("username").toString();
        if (!StringUtil.isNullOrEmpty(username) && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = accountService.userDetailsService().loadUserByUsername(username);
            SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
            UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(
                    userDetails, null, userDetails.getAuthorities()
            );
            token.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            securityContext.setAuthentication(token);
            SecurityContextHolder.setContext(securityContext);
        }

        filterChain.doFilter(request, response);

    }
}
