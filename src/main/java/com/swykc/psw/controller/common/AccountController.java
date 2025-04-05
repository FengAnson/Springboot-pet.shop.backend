package com.swykc.psw.controller.common;

import com.swykc.psw.entity.User;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.service.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/login")
    @SneakyThrows
    private JsonResponse<String> signUp(@RequestBody User user) {
        String token = accountService.generateToken(user);
        return JsonResponse.success(token);
    }

    @PostMapping("/register")
    public JsonResponse<User> register(@RequestBody User user) {
        User u = accountService.register(user);
        return JsonResponse.success(u);
    }

}