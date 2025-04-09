package com.swykc.psw.controller.user;

import com.swykc.psw.controller.support.UserSupport;
import com.swykc.psw.entity.Pet;
import com.swykc.psw.entity.PetOrder;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.model.PageVo;
import com.swykc.psw.repositories.PetOrderRepository;
import com.swykc.psw.repositories.PetRepository;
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

    private final PetRepository petRepository;

    private final UserSupport userSupport;

    @GetMapping("/petOrderList")
    public JsonResponse<PageVo<PetOrder>> getTypeList(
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
        PetOrder dbPetOrder = petOrderRepository.findById(id)
                .orElseThrow(() -> new ConditionException("订单不存在"));
        Pet dbPet = petRepository.findById(dbPetOrder.getPet().getPetId())
                .orElseThrow(() -> new ConditionException("宠物不存在"));
        dbPet.setSaleStatus(false);
        petRepository.save(dbPet);
        petOrderRepository.deleteById(id);
        return JsonResponse.success();
    }

}
