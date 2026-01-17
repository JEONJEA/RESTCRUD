package com.example.RESTCRUD.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ErrorResponseDto {
    private int status;         // HTTP 상태코드
    private String message;     // 에러 메시지
}
