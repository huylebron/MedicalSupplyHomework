package com.example.medicalsuppliesmanagement.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class DailyExportResponse {

    private Long supplyId ;
    private String supplyName ;
    private Integer totalExport ;


}
