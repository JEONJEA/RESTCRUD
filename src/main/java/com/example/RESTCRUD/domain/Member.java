package com.example.RESTCRUD.domain;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class Member {

    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mid;

    @Column(unique = true)
    private String studentNumber;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Builder // 빌더 패턴 추가 (객체 생성 시 편리)
    public Member(String studentNumber, String password, String name, String email) {
        this.studentNumber = studentNumber;
        this.password = password;
        this.name = name;
        this.email = email;
    }

    public void update(String studentNumber, String name, String email) {
        this.studentNumber = studentNumber;
        this.name = name;
        this.email = email;
    }
}
