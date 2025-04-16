package com.swykc.psw.dto.Response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
public class MainResponse {

    private List<TypePetCount> typeStats;
    private Statistics statistics;

    @Data
    @AllArgsConstructor
    public static class Statistics {
        private Long petCount;
        private Long goodCount;
        private Long userCount;
        private Long forumCount;
    }

    @Data
    @AllArgsConstructor
    public static class TypePetCount {
        private String typeName;
        private long petCount;
    }
}
