package com.swykc.psw.controller.admin;

import com.swykc.psw.dto.Request.NoticeRequest;
import com.swykc.psw.entity.Notice;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.model.PageVo;
import com.swykc.psw.repositories.NoticeRepository;
import com.swykc.psw.service.NoticeService;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class NoticeListController {

    private final NoticeRepository noticeRepository;

    private final NoticeService noticeService;

    @GetMapping("/noticeList")
    public JsonResponse<PageVo<Notice>> getNoticeList(
            @RequestParam(name = "pageNum", defaultValue = "0") int pageNum,
            @RequestParam(name = "pageSize", defaultValue = "6") int pageSize,
            @ModelAttribute Notice notice ){
        PageRequest pageRequest = PageRequest.of(pageNum, pageSize);

        Specification<Notice> specification = (root, query, builder) -> {
            Predicate predicate = builder.conjunction();
            if (notice.getNoticeTitle() != null) { predicate = builder.and(predicate, builder.like(root.get("noticeTitle"), "%" + notice.getNoticeTitle() + "%"));}
            if (notice.getNoticeContent() != null) { predicate = builder.and(predicate, builder.like(root.get("noticeContent"), "%" + notice.getNoticeContent() + "%"));}
            return predicate;
        };

        return JsonResponse.success(PageVo.from(noticeRepository.findAll(specification, pageRequest)));
    }

    @GetMapping("/notice/{id}")
    public JsonResponse<Notice> getNotice(@PathVariable Long id){
        Notice dbNotice = noticeRepository.findById(id)
                .orElseThrow(() -> new ConditionException("公告不存在"));
        return JsonResponse.success(dbNotice);
    }

    @PostMapping("/notice")
    public JsonResponse<Notice> createNotice(@RequestBody NoticeRequest noticeRequest) {
        return JsonResponse.success(noticeService.createNotice(noticeRequest));
    }

    @PutMapping("/notice/{id}")
    public JsonResponse<Notice> updateNotice(@PathVariable Long id, @RequestBody NoticeRequest noticeRequest) {
        return JsonResponse.success(noticeService.updateNotice(id, noticeRequest));
    }

    @DeleteMapping("/notice/{id}")
    public JsonResponse<?> deleteNotice(@PathVariable Long id){
        noticeRepository.findById(id)
                .orElseThrow(() -> new ConditionException("论坛不存在"));
        noticeRepository.deleteById(id);
        return JsonResponse.success();
    }

}
