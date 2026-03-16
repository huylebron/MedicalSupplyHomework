package com.example.medicalsuppliesmanagement.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class TopExportResponse {

    private Long supplyId;
    private String supplyName;
    private Integer totalExport;
}
