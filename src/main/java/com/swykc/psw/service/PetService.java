package com.swykc.psw.service;

import cn.hutool.core.lang.Snowflake;
import com.swykc.psw.dto.PetRequest;
import com.swykc.psw.entity.Pet;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.repositories.PetRepository;
import com.swykc.psw.repositories.TypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PetService {

    private final PetRepository petRepository;

    private final Snowflake snowflake;
    private final TypeRepository typeRepository;

    public Pet createPet(PetRequest petRequest) {
        Optional.ofNullable(petRepository.findByPetName(petRequest.getPetName()))
                .ifPresent(p -> { throw new ConditionException("当前宠物已存在");});
        Pet newPet = new Pet();
        newPet.setPetId(snowflake.nextId());
        newPet.setPetName(petRequest.getPetName());
        newPet.setDescription(petRequest.getDescription());
        newPet.setImage("");
        newPet.setColor(petRequest.getColor());
        newPet.setSex(petRequest.getSex());
        newPet.setWeight(petRequest.getWeight());
        newPet.setBirthDate(petRequest.getBirthDate());
        newPet.setSaleStatus(false);
        newPet.setType(typeRepository.findById(petRequest.getTypeId()).orElseThrow(() -> new ConditionException("当前类型不存在")));
        petRepository.save(newPet);
        return newPet;
    }


    public Pet updatePet(Long id, PetRequest petRequest) {
        Pet dbPet = petRepository.findById(id)
                .orElseThrow(() -> new ConditionException("宠物不存在"));
        Optional.ofNullable(petRepository.findByPetName(petRequest.getPetName()))
                .ifPresent(p -> { throw new ConditionException("当前宠物已存在");});
        dbPet.setPetName(petRequest.getPetName());
        dbPet.setDescription(petRequest.getDescription());
        dbPet.setColor(petRequest.getColor());
        dbPet.setSex(petRequest.getSex());
        dbPet.setWeight(petRequest.getWeight());
        dbPet.setBirthDate(petRequest.getBirthDate());
        dbPet.setType(typeRepository.findById(petRequest.getTypeId()).orElseThrow(() -> new ConditionException("当前类型不存在")));

        return null;
    }
}
