package com.swykc.psw.controller.user;

import com.swykc.psw.dto.Request.CommentRequest;
import com.swykc.psw.entity.Pet;
import com.swykc.psw.entity.Type;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.model.PageVo;
import com.swykc.psw.repositories.PetRepository;
import com.swykc.psw.repositories.TypeRepository;
import com.swykc.psw.service.PetService;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class PetController {

    private final PetRepository petRepository;

    private final TypeRepository typeRepository;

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
            if (pet.getSex() != null) { predicate = builder.and(predicate, builder.equal(root.get("sex"), pet.getSex() ));}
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

    @GetMapping("/allTypeList")
    public JsonResponse<List<Type>> getAllTypeList(){
        return JsonResponse.success(typeRepository.findAll());
    }

    @PostMapping("/pet/{id}/comment")
    public JsonResponse<Pet> createComment(@PathVariable Long id, @RequestBody CommentRequest commentRequest){
        return JsonResponse.success(petService.createComment(id, commentRequest));
    }

}
