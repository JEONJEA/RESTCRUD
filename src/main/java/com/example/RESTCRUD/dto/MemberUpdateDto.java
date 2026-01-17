package com.example.RESTCRUD.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class MemberUpdateDto {
    @NotBlank
    private String name;

    @NotBlank
    private String email;
}
