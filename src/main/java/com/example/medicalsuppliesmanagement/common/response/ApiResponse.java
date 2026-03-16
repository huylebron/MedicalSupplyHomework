package com.example.medicalsuppliesmanagement.common.response;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
@Getter
@Builder

public class ApiResponse<T>{

    private final boolean success;
    private final int status;
    private final String message;
    private final T data;
    private final LocalDateTime timestamp;

    public static <T> ApiResponse<T> success(int status , String message , T data ) {
        return ApiResponse.<T>builder()
                .success(true)
                .status(status)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build() ;


    }
    public static <T> ApiResponse<T>  success( int status , T data ) {

        return success(status , "succsess", data) ;

    }
}
