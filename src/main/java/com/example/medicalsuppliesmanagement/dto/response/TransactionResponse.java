package com.example.medicalsuppliesmanagement.dto.response;

import com.example.medicalsuppliesmanagement.entity.TransactionType;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
@Getter
@Builder
public class TransactionResponse {
    private Long id;

    private TransactionType type;

    private Integer amount;

    private Integer quantityBefore;

    private Integer quantityAfter;

    private String note;

    private LocalDateTime createdAt;

}
