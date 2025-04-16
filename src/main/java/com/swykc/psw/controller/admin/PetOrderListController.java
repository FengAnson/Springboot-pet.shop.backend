package com.swykc.psw.controller.admin;

import com.swykc.psw.entity.PetOrder;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.model.PageVo;
import com.swykc.psw.repositories.PetOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class PetOrderListController {

    private final PetOrderRepository petOrderRepository;

    @GetMapping("/petOrderList")
    public JsonResponse<PageVo<PetOrder>> getPetOrderList(
            @RequestParam(name = "pageNum", defaultValue = "0") int pageNum,
            @RequestParam(name = "pageSize", defaultValue = "6") int pageSize
    ){
        PageRequest pageRequest = PageRequest.of(pageNum, pageSize);
        return JsonResponse.success(PageVo.from(petOrderRepository.findAll(pageRequest)));
    }

    @PutMapping("/petOrderShipment/{id}")
    public JsonResponse<PetOrder> updateShipment(@PathVariable Long id){
        PetOrder dbPetOrder = petOrderRepository.findById(id)
                .orElseThrow(() -> new ConditionException("订单不存在"));
        dbPetOrder.setShippingStatus(true);
        return JsonResponse.success(petOrderRepository.save(dbPetOrder));
    }

    @PutMapping("/petOrderCancelShipment/{id}")
    public JsonResponse<PetOrder> updateCancelShipment(@PathVariable Long id){
        PetOrder dbPetOrder = petOrderRepository.findById(id)
                .orElseThrow(() -> new ConditionException("订单不存在"));
        dbPetOrder.setShippingStatus(false);
        return JsonResponse.success(petOrderRepository.save(dbPetOrder));
    }

}
