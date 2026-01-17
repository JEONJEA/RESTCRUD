package com.example.RESTCRUD.dto;

import com.example.RESTCRUD.domain.Member;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class MemberJoinDto {

    @NotBlank
    private String studentNumber;

    @NotBlank
    private String name;

    @NotBlank
    private String email;

    @NotBlank
    private String password;

    public Member toEntity(String encodedPassword) {
        return Member.builder()
                .studentNumber(studentNumber)
                .password(encodedPassword)
                .name(name)
                .email(email)
                .build();

    }
}
