package com.example.RESTCRUD.service;

import com.example.RESTCRUD.domain.Member;
import com.example.RESTCRUD.dto.MemberJoinDto;
import com.example.RESTCRUD.dto.MemberRequestDto;
import com.example.RESTCRUD.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    // 회원가입
    @Transactional
    public Long join(MemberJoinDto memberJoinDto) {
        if(memberRepository.existsByStudentNumber(memberJoinDto.getStudentNumber())) {
            throw new DuplicateKeyException("이미 회원가입 된 학번입니다.");
        }
        // findBy는 모든 데이터를 읽어와서 객체 생성하므로 비효율적
        // existsBy는 객체 생성 X, 1번만 처리하면 됨

        return memberRepository.save(memberJoinDto.toEntity()).getMid();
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