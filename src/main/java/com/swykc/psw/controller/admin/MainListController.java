package com.swykc.psw.controller.admin;

import com.swykc.psw.dto.Response.MainResponse;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class MainListController {

    private final PetRepository petRepository;
    private final GoodRepository goodRepository;
    private final UserRepository userRepository;
    private final ForumRepository forumRepository;

    @RequestMapping("/mainList")
    public JsonResponse<MainResponse> mainMenu(){
        MainResponse mainResponse = new MainResponse();

        MainResponse.Statistics statistics = new MainResponse.Statistics(
                petRepository.count(),
                goodRepository.count(),
                userRepository.count(),
                forumRepository.count()
        );
        List<MainResponse.TypePetCount> petTypeStats = petRepository.countPetsByType().stream()
                .map(row -> new MainResponse.TypePetCount((String) row[0], (Long) row[1]))
                .collect(Collectors.toList());

        mainResponse.setStatistics(statistics);
        mainResponse.setTypeStats(petTypeStats);
        return JsonResponse.success(mainResponse);
    }

}
