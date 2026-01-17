package com.example.RESTCRUD.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {

    // 토큰 서명에 관리할 키(실무에서는 환경 변수로 관리)
    private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // 1시간 유지
    private final long tokenValidityInMilliSeconds = 1000L * 60 * 60;

    // 토큰 생성 메서드
    public String createToken(String studentNumber) {
        Date now = new Date();
        Date validity = new Date(now.getTime() + tokenValidityInMilliSeconds);

        return Jwts.builder()
                .setSubject(studentNumber) // 토큰에 담을 정보(학번)
                .setIssuedAt(now)
                .setExpiration(validity)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
}
