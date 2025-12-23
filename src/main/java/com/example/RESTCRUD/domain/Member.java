package com.example.RESTCRUD.domain;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@NoArgsConstructor
public class Member {

    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mid;

    @Column
    private String name;

    @Column(unique = true)
    private String email;

    @Builder // 빌더 패턴 추가 (객체 생성 시 편리)
    public Member(String name, String email) {
        this.name = name;
        this.email = email;
    }
}
