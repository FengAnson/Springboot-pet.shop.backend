package com.swykc.psw.controller.user;

import com.swykc.psw.controller.support.UserSupport;
import com.swykc.psw.entity.User;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.repositories.UserRepository;
import com.swykc.psw.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    private final UserService userService;

    private final UserSupport userSupport;

    @GetMapping("/user")
    public JsonResponse<User> getUser(){
        User currentUser = userSupport.getCurrentUser();
        return JsonResponse.success(currentUser);
    }

    @PutMapping("/user")
    public JsonResponse<User> updateUser(@RequestBody User user) {
        return JsonResponse.success(userService.updateUser(userSupport.getCurrentUserId(), user));
    }

    @PostMapping("/user/uploadAvatar")
    @SneakyThrows
    public JsonResponse<User> uploadUserAvatar(MultipartFile file) {
        return JsonResponse.success(userService.uploadUserAvatar(userSupport.getCurrentUserId(), file));
    }

}
