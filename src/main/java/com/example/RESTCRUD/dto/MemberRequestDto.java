package com.example.RESTCRUD.dto;

import com.example.RESTCRUD.domain.Member;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class MemberRequestDto {
    private String studentNumber;
    private String name;
    private String email;

    public Member toEntity() {
        return Member.builder()
                .studentNumber(studentNumber)
                .name(name)
                .email(email)
                .build();


    }
}
