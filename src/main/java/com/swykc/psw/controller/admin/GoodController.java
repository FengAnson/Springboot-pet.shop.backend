package com.swykc.psw.controller.admin;

import com.swykc.psw.dto.GoodRequest;
import com.swykc.psw.dto.PetRequest;
import com.swykc.psw.entity.Good;
import com.swykc.psw.entity.Pet;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.model.PageVo;
import com.swykc.psw.repositories.GoodRepository;
import com.swykc.psw.service.GoodService;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class GoodController {

    private final GoodRepository goodRepository;

    private final GoodService goodService;

    @GetMapping("/goodList")
    public JsonResponse<PageVo<Good>> getGoodList(
            @RequestParam(name = "pageIndex", defaultValue = "0") int pageIndex,
            @RequestParam(name = "pageSize", defaultValue = "6") int pageSize,
            @ModelAttribute Good good) {

        PageRequest pageRequest = PageRequest.of(pageIndex, pageSize);

        Specification<Good> specification = (root, query, builder) -> {
            Predicate predicate = builder.conjunction();
            if (good.getGoodName() != null) { predicate = builder.and(predicate, builder.like(root.get("goodName"), "%" + good.getGoodName() + "%"));}
            return predicate;
        };

        return JsonResponse.success(PageVo.from(goodRepository.findAll(specification, pageRequest)));
    }

    @GetMapping("/good/{id}")
    public JsonResponse<Good> getGood(@PathVariable Long id){
        Good dbGood = goodRepository.findById(id)
                .orElseThrow(() -> new ConditionException("商品不存在"));
        return JsonResponse.success(dbGood);
    }

    @PostMapping("/good")
    public JsonResponse<Good> createGood(@RequestBody GoodRequest goodRequest){
        return JsonResponse.success(goodService.createGood(goodRequest));
    }

    @PutMapping("/good/{id}")
    public JsonResponse<Good> updateGood(@PathVariable Long id, @RequestBody GoodRequest goodRequest){
        return JsonResponse.success(goodService.updateGood(id, goodRequest));
    }

    @DeleteMapping("/good/{id}")
    public JsonResponse<?> deleteGood(@PathVariable Long id){
        goodRepository.findById(id)
                .orElseThrow(() -> new ConditionException("商品不存在"));
        goodRepository.deleteById(id);
        return JsonResponse.success();
    }

    @PostMapping("/good/{id}/uploadImage")
    public JsonResponse<Good> uploadImage(@PathVariable Long id, MultipartFile file) throws Exception {
        return JsonResponse.success(goodService.uploadGoodImage(id, file));
    }


}
