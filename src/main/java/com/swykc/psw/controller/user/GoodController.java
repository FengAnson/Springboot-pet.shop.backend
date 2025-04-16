package com.swykc.psw.controller.user;

import com.swykc.psw.entity.Good;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.model.PageVo;
import com.swykc.psw.repositories.GoodRepository;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class GoodController {

    private final GoodRepository goodRepository;

    @GetMapping("/goodList")
    public JsonResponse<PageVo<Good>> getGoodList(
            @RequestParam(name = "pageNum", defaultValue = "0") int pageNum,
            @RequestParam(name = "pageSize", defaultValue = "6") int pageSize,
            @RequestParam(name = "minPrice", required = false) BigDecimal minPrice,
            @RequestParam(name = "maxPrice", required = false) BigDecimal maxPrice,
            @ModelAttribute Good good) {

        PageRequest pageRequest = PageRequest.of(pageNum, pageSize);

        Specification<Good> specification = (root, query, builder) -> {
            Predicate predicate = builder.conjunction();
            if (good.getGoodName() != null) { predicate = builder.and(predicate, builder.like(root.get("goodName"), "%" + good.getGoodName() + "%"));}
            if (minPrice != null) { predicate = builder.and(predicate, builder.greaterThanOrEqualTo(root.get("price"), minPrice));}
            if (maxPrice != null) { predicate = builder.and(predicate, builder.lessThanOrEqualTo(root.get("price"), maxPrice));}
            return predicate;
        };

        return JsonResponse.success(PageVo.from(goodRepository.findAll(specification, pageRequest)));
    }

}
