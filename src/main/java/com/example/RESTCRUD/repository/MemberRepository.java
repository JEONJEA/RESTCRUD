package com.example.RESTCRUD.repository;

import com.example.RESTCRUD.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    //                                           Member 엔티티, PK 자료형 Long

    // 학번으로 회원 찾기 (중복 검증)
    Optional<Member> findByStudentNumber(String studentNumber);

    // 이메일로 회원 찾기 (중복 검증)
    Optional<Member> findByEmail(String email);

    void deleteByStudentNumber(String studentNumber);

    // 학번으로 회원찾기, findBy보다 빠름(효율적)
    boolean existsByStudentNumber(String studentNumber);
}
