package com.swykc.psw.dto.Request;

import lombok.Data;

@Data
public class PetRequest {

    String petName;
    String description;
    String color;
    String sex;
    String weight;
    Long birthDate;

    Long typeId;

}
