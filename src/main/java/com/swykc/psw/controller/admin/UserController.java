package com.swykc.psw.controller.admin;

import com.swykc.psw.http.JsonResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    @GetMapping
    private JsonResponse<String> text(){
        return JsonResponse.success("你已经登录成功");
    }

}
