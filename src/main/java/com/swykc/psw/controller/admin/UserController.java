package com.swykc.psw.controller.admin;

import com.swykc.psw.entity.User;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.model.PageVo;
import com.swykc.psw.repositories.UserRepository;
import com.swykc.psw.service.UserService;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @GetMapping("/userList")
    public JsonResponse<PageVo<User>> getUserList(
            @RequestParam(name = "pageIndex", defaultValue = "0") int pageIndex,
            @RequestParam(name = "pageSize", defaultValue = "6") int pageSize,
            User user ){
        PageRequest pageRequest = PageRequest.of(pageIndex, pageSize);

        Specification<User> specification = (root, query, builder) -> {
            Predicate predicate = builder.conjunction();
            if (user.getUsername() != null) { predicate = builder.and(predicate, builder.like(root.get("username"), "%" + user.getUsername() + "%"));}
            if (user.getSex() != null) { predicate = builder.and(predicate, builder.equal(root.get("sex"), user.getSex()));}
            if (user.getAge() != null) { predicate = builder.and(predicate, builder.equal(root.get("age"), user.getAge()));}
            return predicate;
        };

        return JsonResponse.success(PageVo.from(userRepository.findAll(specification, pageRequest)));
    }

    @GetMapping("/user/{id}")
    public JsonResponse<User> getUser(@PathVariable Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ConditionException("账户不存在"));
        return JsonResponse.success(user);
    }

    @PostMapping("/user")
    public JsonResponse<User> createUser(@RequestBody User user) {
        return JsonResponse.success(userService.createUser(user));
    }

    @PutMapping("/user/{id}")
    public JsonResponse<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        return JsonResponse.success(userService.updateUser(id, user));
    }

    @PostMapping("/user/{id}/uploadAvatar")
    public JsonResponse<User> uploadUserAvatar(@PathVariable Long id, MultipartFile file) throws Exception {
        return JsonResponse.success(userService.uploadUserAvatar(id, file));
    }

    @DeleteMapping("/user/{id}")
    public JsonResponse<User> delUser(@PathVariable Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ConditionException("账户不存在"));
        return JsonResponse.success(user);
    }

}
