package com.example.RESTCRUD.controller;

import com.example.RESTCRUD.dto.MemberRequestDto;
import com.example.RESTCRUD.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService memberService;

    // 회원가입 "/api/members/join"
    @PostMapping("/join")
    public Long join(@Valid @RequestBody MemberRequestDto memberRequestDto) {
        return memberService.join(memberRequestDto);
    }

    // 회원 정보 수정 "/api/members/{studentNumber}"
    @PutMapping("/{studentNumber}")
    public String update(@PathVariable String studentNumber,@Valid @RequestBody MemberRequestDto memberRequestDto) {
        memberService.update(studentNumber, memberRequestDto.getName(), memberRequestDto.getEmail());

        return studentNumber + "번 학생 정보가 수정되었습니다.";
    }

    // 회원삭제 "/api/members/{studentNumber}"
    @DeleteMapping("/{studentNumber}")
    public String delete(@PathVariable String studentNumber) {
        memberService.delete(studentNumber);

        return studentNumber + "번 학생이 탈퇴되었습니다.";
    }

}
