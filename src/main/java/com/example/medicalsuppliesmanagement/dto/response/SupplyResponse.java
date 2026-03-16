package com.example.medicalsuppliesmanagement.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SupplyResponse {
    private Long id;

    private String name;

    private String specification;

    private String provider;

    private String unit;

    private Integer quantity;

}
