package com.example.RESTCRUD.service;

import com.example.RESTCRUD.entity.Member;
import com.example.RESTCRUD.dto.MemberJoinDto;
import com.example.RESTCRUD.dto.MemberLoginDto;
import com.example.RESTCRUD.jwt.JwtTokenProvider;
import com.example.RESTCRUD.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    // 회원가입
    @Transactional
    public Long join(MemberJoinDto memberJoinDto) {
        if(memberRepository.existsByStudentNumber(memberJoinDto.getStudentNumber())) {
            throw new DuplicateKeyException("이미 회원가입 된 학번입니다.");
        }
        // 비밀번호 암호화 수행
        String encodedPassword = passwordEncoder.encode(memberJoinDto.getPassword());

        // 암호화된 비밀번호를 넘겨서 엔티티 생성
        return memberRepository.save(memberJoinDto.toEntity(encodedPassword)).getMid();
    }

    @Transactional(readOnly = true)
    public String login(MemberLoginDto memberLoginDto) {
        // 1. 학번으로 회원 조회
        Member member = memberRepository.findByStudentNumber(memberLoginDto.getStudentNumber())
                .orElseThrow(() -> new IllegalArgumentException("가입되지 않은 학번입니다."));

        // 2. 비밀번호 일치 여부 확인(BCrypt)
        if(!passwordEncoder.matches(memberLoginDto.getPassword(), member.getPassword())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        // 3. 인증 성공
        return jwtTokenProvider.createToken(member.getStudentNumber());
    }

    // 정보 수정
    @Transactional
    public void update(String studentNumber, String name, String email) {
        Member member = memberRepository.findByStudentNumber(studentNumber)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 학번입니다."));

        member.update(studentNumber, name, email);
    }

    // 회원 탈퇴
    @Transactional
    public void delete(String studentNumber) {
        Member member = memberRepository.findByStudentNumber(studentNumber)
                        .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다."));

        memberRepository.deleteByStudentNumber(studentNumber);
    }

}