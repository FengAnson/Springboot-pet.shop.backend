package com.swykc.psw.controller.user;

import com.swykc.psw.entity.Notice;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.model.PageVo;
import com.swykc.psw.repositories.NoticeRepository;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class NoticeController {

    private final NoticeRepository noticeRepository;

    @GetMapping("/noticeList")
    public JsonResponse<PageVo<Notice>> getNoticeList(
            @RequestParam(name = "pageNum", defaultValue = "0") int pageNum,
            @RequestParam(name = "pageSize", defaultValue = "6") int pageSize,
            @ModelAttribute Notice notice ){
        PageRequest pageRequest = PageRequest.of(pageNum, pageSize,
                Sort.by(Sort.Direction.DESC, "createdAt"));

        Specification<Notice> specification = (root, query, builder) -> {
            Predicate predicate = builder.conjunction();
            if (notice.getNoticeTitle() != null) { predicate = builder.and(predicate, builder.like(root.get("noticeTitle"), "%" + notice.getNoticeTitle() + "%"));}
            if (notice.getNoticeContent() != null) { predicate = builder.and(predicate, builder.like(root.get("noticeContent"), "%" + notice.getNoticeContent() + "%"));}
            return predicate;
        };

        return JsonResponse.success(PageVo.from(noticeRepository.findAll(specification, pageRequest)));
    }

}
