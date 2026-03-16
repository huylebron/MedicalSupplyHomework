package com.example.medicalsuppliesmanagement.common.response;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Builder
public class ErrorResponse {

    private final boolean success;
    private final int status;
    private final String message;
    private final String error;
    private final Map<String, String> details;
    private final LocalDateTime timestamp;


    public static ErrorResponse of(int status, String error, String message, Map<String, String> details) {

        return ErrorResponse.builder()
                .success(false)
                .status(status)
                .error(error)
                .message(message)
                .details(details)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static ErrorResponse of(int status, String error, String message) {
        return of(status, error, message, null);
    }


}
