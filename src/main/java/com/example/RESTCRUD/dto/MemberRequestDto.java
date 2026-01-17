//package com.example.RESTCRUD.dto;
//
//import com.example.RESTCRUD.domain.Member;
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//
//@Getter
//@NoArgsConstructor
//public class MemberRequestDto {
//    @NotBlank
//    private String studentNumber;
//
//    @NotBlank
//    private String password;
//
//    @NotBlank
//    private String name;
//
//    @Email @NotBlank
//    private String email;
//
//    public Member toEntity() {
//        return Member.builder()
//                .studentNumber(studentNumber)
//                .name(name)
//                .email(email)
//                .build();
//
//
//    }
//}
