package com.swykc.psw.dto.Response;

import com.swykc.psw.entity.Pet;
import com.swykc.psw.entity.Type;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RecommendationPetResponse {

    private Long petId;
    private String petName;
    private String image;
    private String color;
    private String sex;
    private String weight;
    private String streamUrl;
    private Type type;

    public RecommendationPetResponse(Pet pet) {
        this.petId = pet.getPetId();
        this.petName = pet.getPetName();
        this.image = pet.getImage();
        this.color = pet.getColor();
        this.sex = pet.getSex();
        this.weight = pet.getWeight();
        this.streamUrl = pet.getStreamUrl();
        this.type = pet.getType();
    }
}
