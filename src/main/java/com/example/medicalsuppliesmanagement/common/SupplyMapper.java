package com.example.medicalsuppliesmanagement.common;

import com.example.medicalsuppliesmanagement.dto.response.SupplyResponse;
import com.example.medicalsuppliesmanagement.entity.Supply;

public class SupplyMapper {


    public static SupplyResponse toResponse (Supply supply) {

        return SupplyResponse.builder()
                .id(supply.getId())
                .name(supply.getName())
                .specification(supply.getSpecification())
                .provider(supply.getProvider())
                .unit(supply.getUnit())
                .quantity(supply.getQuantity())
                .build() ;

    }
}
