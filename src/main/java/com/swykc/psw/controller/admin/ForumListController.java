package com.swykc.psw.controller.admin;

import com.swykc.psw.dto.Request.ForumRequest;
import com.swykc.psw.entity.Forum;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.model.PageVo;
import com.swykc.psw.repositories.ForumRepository;
import com.swykc.psw.service.ForumService;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class ForumListController {

    private final ForumRepository forumRepository;

    private final ForumService forumService;

    @GetMapping("/forumList")
    public JsonResponse<PageVo<Forum>> getForumList(
            @RequestParam(name = "pageNum", defaultValue = "0") int pageNum,
            @RequestParam(name = "pageSize", defaultValue = "6") int pageSize,
            @ModelAttribute Forum forum) {

        PageRequest pageRequest = PageRequest.of(pageNum, pageSize);

        Specification<Forum> specification = (root, query, builder) -> {
            Predicate predicate = builder.conjunction();
            if (forum.getForumTitle() != null) { predicate = builder.and(predicate, builder.like(root.get("forumTitle"), "%" + forum.getForumTitle() + "%"));}
            if (forum.getForumContent() != null) { predicate = builder.and(predicate, builder.like(root.get("forumContent"), "%" + forum.getForumContent() + "%"));}
            return predicate;
        };

        return JsonResponse.success(PageVo.from(forumRepository.findAll(specification, pageRequest)));
    }

    @GetMapping("/forum/{id}")
    public JsonResponse<Forum> getForum(@PathVariable Long id){
        Forum dbForum = forumRepository.findById(id)
                .orElseThrow(() -> new ConditionException("论坛不存在"));
        return JsonResponse.success(dbForum);
    }

    @PostMapping("/forum")
    public JsonResponse<Forum> createForum(@RequestBody ForumRequest forumRequest){
        return JsonResponse.success(forumService.createForum(forumRequest));
    }

    @PutMapping("/forum/{id}")
    public JsonResponse<Forum> updateForum(@PathVariable Long id, @RequestBody ForumRequest forumRequest){
        return JsonResponse.success(forumService.updateForum(id, forumRequest));
    }

    @DeleteMapping("/forum/{id}")
    public JsonResponse<?> deleteForum(@PathVariable Long id){
        forumRepository.findById(id)
                .orElseThrow(() -> new ConditionException("论坛不存在"));
        forumRepository.deleteById(id);
        return JsonResponse.success();
    }

    @PostMapping("/forum/{id}/uploadImage")
    @SneakyThrows
    public JsonResponse<Forum> uploadImage(@PathVariable Long id, MultipartFile file) {
        return JsonResponse.success(forumService.uploadForumImage(id, file));
    }

}
