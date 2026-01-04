package com.example.RESTCRUD.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
public class MemberLoginDto {

    @NotBlank
    private String studentNumber;

    @NotBlank
    private String password;
}
