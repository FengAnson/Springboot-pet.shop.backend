package com.swykc.psw.controller.user;

import com.swykc.psw.dto.Response.RecommendationPetResponse;
import com.swykc.psw.entity.Pet;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.repositories.PetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class MainController {

    private final PetRepository petRepository;

    @GetMapping("/mainList")
    public JsonResponse<List<RecommendationPetResponse>> getPetList() {
        List<Pet> pets = petRepository.findRandomPets(8); // 随机8条
        List<RecommendationPetResponse> recommendationPetResponses = pets.stream()
                .map(RecommendationPetResponse::new)
                .collect(Collectors.toList());
        return JsonResponse.success(recommendationPetResponses);
    }

}
