package com.swykc.psw.controller.admin;

import com.swykc.psw.entity.GoodOrder;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.model.PageVo;
import com.swykc.psw.repositories.GoodOrderRepository;
import com.swykc.psw.service.GoodOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class GoodOrderListController {

    private final GoodOrderRepository goodOrderRepository;

    private final GoodOrderService goodOrderService;

    @GetMapping("/goodOrderList")
    public JsonResponse<PageVo<GoodOrder>> getGoodOrderList(
            @RequestParam(name = "pageNum", defaultValue = "0") int pageNum,
            @RequestParam(name = "pageSize", defaultValue = "6") int pageSize
    ){
        PageRequest pageRequest = PageRequest.of(pageNum, pageSize);
        return JsonResponse.success(PageVo.from(goodOrderRepository.findAll(pageRequest)));
    }

    @PutMapping("/goodOrderShipment/{id}")
    public JsonResponse<GoodOrder> updateShipment(@PathVariable Long id){
        GoodOrder dbGoodOrder = goodOrderRepository.findById(id)
                .orElseThrow(() -> new ConditionException("订单不存在"));
        dbGoodOrder.setShippingStatus(true);
        return JsonResponse.success(goodOrderRepository.save(dbGoodOrder));
    }

    @PutMapping("/goodOrderCancelShipment/{id}")
    public JsonResponse<GoodOrder> updateCancelShipment(@PathVariable Long id){
        GoodOrder dbGoodOrder = goodOrderRepository.findById(id)
                .orElseThrow(() -> new ConditionException("订单不存在"));
        dbGoodOrder.setShippingStatus(false);
        return JsonResponse.success(goodOrderRepository.save(dbGoodOrder));
    }

}
