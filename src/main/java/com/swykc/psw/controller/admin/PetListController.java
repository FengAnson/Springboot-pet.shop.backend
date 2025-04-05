package com.swykc.psw.controller.admin;

import com.swykc.psw.dto.Request.PetRequest;
import com.swykc.psw.entity.Pet;
import com.swykc.psw.entity.Type;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.model.PageVo;
import com.swykc.psw.repositories.PetRepository;
import com.swykc.psw.service.PetService;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class PetListController {

    private final PetRepository petRepository;

    private final PetService petService;

    @GetMapping("/petList")
    public JsonResponse<PageVo<Pet>> getPetList(
            @RequestParam(name = "pageNum", defaultValue = "0") int pageNum,
            @RequestParam(name = "pageSize", defaultValue = "6") int pageSize,
            @ModelAttribute Pet pet,
            @ModelAttribute Type type) {

        PageRequest pageRequest = PageRequest.of(pageNum, pageSize);

        Specification<Pet> specification = (root, query, builder) -> {
            Predicate predicate = builder.conjunction();
            if (pet.getPetName() != null) { predicate = builder.and(predicate, builder.like(root.get("petName"), "%" + pet.getPetName() + "%"));}
            if (type != null && type.getTypeId() != null) { predicate = builder.and(predicate, builder.equal(root.get("type").get("typeId"), type.getTypeId()));}
            return predicate;
        };

        return JsonResponse.success(PageVo.from(petRepository.findAll(specification, pageRequest)));
    }

    @GetMapping("/pet/{id}")
    public JsonResponse<Pet> getPet(@PathVariable Long id){
        Pet dbPet = petRepository.findById(id)
                .orElseThrow(() -> new ConditionException("宠物不存在"));
        return JsonResponse.success(dbPet);
    }

    @PostMapping("/pet")
    public JsonResponse<Pet> createPet(@RequestBody PetRequest petRequest){
        return JsonResponse.success(petService.createPet(petRequest));
    }

    @PutMapping("/pet/{id}")
    public JsonResponse<Pet> updatePet(@PathVariable Long id, @RequestBody PetRequest petRequest) {
        return JsonResponse.success(petService.updatePet(id, petRequest));
    }

    @DeleteMapping("/pet/{id}")
    public JsonResponse<?> deletePet(@PathVariable Long id){
        petRepository.findById(id)
                .orElseThrow(() -> new ConditionException("宠物不存在"));
        petRepository.deleteById(id);
        return JsonResponse.success();
    }

    @PostMapping("/pet/{id}/uploadImage")
    @SneakyThrows
    public JsonResponse<Pet> uploadImage(@PathVariable Long id, MultipartFile file) {
        return JsonResponse.success(petService.uploadPetImage(id, file));
    }

}
