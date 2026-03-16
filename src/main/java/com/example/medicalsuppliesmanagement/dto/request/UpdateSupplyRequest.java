package com.example.medicalsuppliesmanagement.dto.request;

import jakarta.validation.constraints.NotBlank;

public class UpdateSupplyRequest {

    @NotBlank( message = "Mame mmust me not blank")
    private String name ;


    private String specification ;
    private String provider ;

}
