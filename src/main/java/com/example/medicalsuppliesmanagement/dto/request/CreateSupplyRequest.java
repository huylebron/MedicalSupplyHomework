package com.example.medicalsuppliesmanagement.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateSupplyRequest {

    @NotBlank(message = "name must be not be blank")
    private String name ;

    private String specification ;
    @NotBlank( message = "provider must be not blank")
    private String provider ;

    @NotBlank( message = "unit must be not blank")
    private String unit ;


}
