package com.example.RESTCRUD.controller;

import com.example.RESTCRUD.dto.MemberJoinDto;
import com.example.RESTCRUD.dto.MemberLoginDto;
import com.example.RESTCRUD.dto.MemberUpdateDto;
import com.example.RESTCRUD.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService memberService;

    // 회원가입 "/api/members/join"
    @PostMapping("/join")
    public Long join(@Valid @RequestBody MemberJoinDto memberJoinDto) {
        return memberService.join(memberJoinDto);
    }

    // 로그인 "/api/members/login"
    @PostMapping("/login")
    public String login(@RequestBody MemberLoginDto memberLoginDto) {
        log.info("로그인 시도 학번 : {}", memberLoginDto.getStudentNumber());

        String token = memberService.login(memberLoginDto);

        log.info("로그인 성공, 토큰 발행 완료");

        return token;
    }

    // 회원 정보 수정 "/api/members/{studentNumber}"
    @PutMapping("/{studentNumber}")
    public String update(@PathVariable String studentNumber,@Valid @RequestBody MemberUpdateDto memberUpdateDto) {
        memberService.update(studentNumber, memberUpdateDto.getName(), memberUpdateDto.getEmail());

        return studentNumber + "번 학생 정보가 수정되었습니다.";
    }

    // 회원삭제 "/api/members/{studentNumber}"
    @DeleteMapping("/{studentNumber}")
    public String delete(@PathVariable String studentNumber) {
        memberService.delete(studentNumber);

        return studentNumber + "번 학생이 탈퇴되었습니다.";
    }

}
