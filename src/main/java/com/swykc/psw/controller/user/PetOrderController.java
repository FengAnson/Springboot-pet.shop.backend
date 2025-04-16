package com.swykc.psw.controller.user;

import com.swykc.psw.controller.support.UserSupport;
import com.swykc.psw.entity.PetOrder;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.model.PageVo;
import com.swykc.psw.repositories.PetOrderRepository;
import com.swykc.psw.service.PetOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class PetOrderController {

    private final PetOrderRepository petOrderRepository;

    private final PetOrderService petOrderService;

    private final UserSupport userSupport;

    @GetMapping("/petOrderList")
    public JsonResponse<PageVo<PetOrder>> getPetOrderList(
            @RequestParam(name = "pageNum", defaultValue = "0") int pageNum,
            @RequestParam(name = "pageSize", defaultValue = "6") int pageSize
    ){
        PageRequest pageRequest = PageRequest.of(pageNum, pageSize);
        return JsonResponse.success(PageVo.from(petOrderRepository.findByUser(userSupport.getCurrentUser(), pageRequest)));
    }

    @PostMapping("/petOrder/{id}")
    public JsonResponse<PetOrder> createPetOrder(@PathVariable Long id){
        return JsonResponse.success(petOrderService.createPetOrder(id));
    }

    @DeleteMapping("/petOrder/{id}")
    public JsonResponse<?> deletePetOrder(@PathVariable Long id) {
        petOrderService.deletePetOrder(id);
        return JsonResponse.success();
    }

}
