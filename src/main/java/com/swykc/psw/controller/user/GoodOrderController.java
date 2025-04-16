package com.swykc.psw.controller.user;

import com.swykc.psw.controller.support.UserSupport;
import com.swykc.psw.dto.Request.GoodOrderRequest;
import com.swykc.psw.entity.GoodOrder;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.model.PageVo;
import com.swykc.psw.repositories.GoodOrderRepository;
import com.swykc.psw.service.GoodOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class GoodOrderController {

    private final GoodOrderRepository goodOrderRepository;

    private final UserSupport userSupport;

    private final GoodOrderService goodOrderService;

    @GetMapping("/goodOrderList")
    public JsonResponse<PageVo<GoodOrder>> getGoodOrderList(
            @RequestParam(name = "pageNum", defaultValue = "0") int pageNum,
            @RequestParam(name = "pageSize", defaultValue = "6") int pageSize
    ){
        PageRequest pageRequest = PageRequest.of(pageNum, pageSize);
        return JsonResponse.success(PageVo.from(goodOrderRepository.findByUser(userSupport.getCurrentUser(), pageRequest)));
    }

    @PostMapping("/goodOrder/{id}")
    public JsonResponse<GoodOrder> createGoodOrder(@PathVariable Long id, @RequestBody GoodOrderRequest goodOrderRequest){
        return JsonResponse.success(goodOrderService.createGoodOrder(id, goodOrderRequest));
    }

    @DeleteMapping("/goodOrder/{id}")
    public JsonResponse<?> deleteGoodOrder(@PathVariable Long id) {
        goodOrderService.deleteGoodOrder(id);
        return JsonResponse.success();
    }

}
