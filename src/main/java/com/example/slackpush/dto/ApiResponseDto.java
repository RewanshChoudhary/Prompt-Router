package com.example.slackpush.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatusCode;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponseDto<T> {


    private String message;
    private T data;


    public static <T> ApiResponseDto<T> success(T data) {
        return ApiResponseDto.<T>builder()
                .message("Success")
                .data(data)
                .build();
    }

    public static <T> ApiResponseDto<T> success(T data, String message) {
        return ApiResponseDto.<T>builder()

                .message(message)
                .data(data)
                .build();
    }

    public static <T> ApiResponseDto<T> error(HttpStatusCode status, String message) {
        return ApiResponseDto.<T>builder()

                .message(message)
                .build();
    }
}