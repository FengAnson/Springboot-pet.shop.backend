package com.swykc.psw.service;

import cn.hutool.core.lang.Snowflake;
import com.swykc.psw.controller.support.UserSupport;
import com.swykc.psw.entity.Pet;
import com.swykc.psw.entity.PetOrder;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.repositories.PetOrderRepository;
import com.swykc.psw.repositories.PetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PetOrderService {

    private final PetOrderRepository petOrderRepository;

    private final PetRepository petRepository;

    private final UserSupport userSupport;

    private final Snowflake snowflake;

    public PetOrder createPetOrder(Long id) {
        Pet dbPet = petRepository.findById(id)
                .orElseThrow(() -> new ConditionException("宠物不存在"));
        dbPet.setSaleStatus(true);
        petRepository.save(dbPet);
        PetOrder newPetOrder = new PetOrder();
        newPetOrder.setPetOrderId(snowflake.nextId());
        newPetOrder.setUser(userSupport.getCurrentUser());
        newPetOrder.setPet(dbPet);
        newPetOrder.setShippingStatus(false);
        petOrderRepository.save(newPetOrder);
        return petOrderRepository.findById(newPetOrder.getPetOrderId())
                .orElseThrow(() -> new ConditionException("订单不存在"));
    }

    public void deletePetOrder(Long id) {
        PetOrder dbPetOrder = petOrderRepository.findById(id)
                .orElseThrow(() -> new ConditionException("订单不存在"));
        Pet dbPet = dbPetOrder.getPet();
        dbPet.setSaleStatus(false);
        petRepository.save(dbPet);
        petOrderRepository.deleteById(id);
    }
}
