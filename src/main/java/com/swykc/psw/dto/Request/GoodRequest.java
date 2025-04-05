package com.swykc.psw.dto.Request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class GoodRequest {

    private String goodName;
    private BigDecimal price;
    private Integer stock;
    private String description;

}
