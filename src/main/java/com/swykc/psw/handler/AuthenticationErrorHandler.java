package com.swykc.psw.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.swykc.psw.http.JsonResponse;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class AuthenticationErrorHandler {

    @Autowired
    private ObjectMapper objectMapper;

    // 统一处理认证错误，并允许设置不同的 HTTP 状态码
    public void handleAuthenticationError(HttpServletResponse response, int statusCode, String code, String message) throws IOException {
        response.setStatus(statusCode);
        response.setContentType("application/json;charset=UTF-8");
        JsonResponse<String> jsonResponse = JsonResponse.error(code, message);
        response.getWriter().write(objectMapper.writeValueAsString(jsonResponse));
    }
}