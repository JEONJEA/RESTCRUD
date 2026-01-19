package com.example.RESTCRUD.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {

    // 토큰 서명에 관리할 키(실무에서는 환경 변수로 관리)
    // 서버만 알고 있는 비밀키 (최소 32자 이상의 랜덤 문자열 권장)
    private final String secretKey = "vmfhaltjsghlrshdusqhshterwaitUnitllIdie";

    // 1시간 유지
    private final long tokenValidityInMilliSeconds = 1000L * 60 * 30;

    // 토큰 생성 메서드
    public String createToken(String studentNumber) {
        Date now = new Date();
        Date validity = new Date(now.getTime() + tokenValidityInMilliSeconds);

        return Jwts.builder()
                .setSubject(studentNumber) // 토큰에 담을 정보(학번)
                .setIssuedAt(now)
                .setExpiration(validity)
                .signWith(SignatureAlgorithm.HS256, secretKey)
                .compact();
    }

    // 토큰에서 학번 추출
    public String getStudentNumber(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject(); // 생성 시 학번을 Subject에 넣었으므로 다시 꺼냅니다.
    }

    // 토큰의 유효성 + 만료일자 확인
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            // 토큰이 위조되었거나, 만료되었을 경우 false 반환
            return false;
        }
    }

    // JwtTokenProvider 내부 추가
    public Authentication getAuthentication(String token) {
        String studentNumber = this.getStudentNumber(token);

        // 사용자의 상세 정보를 담은 객체를 만듭니다. (일단 패스워드는 빈값으로)
        UserDetails userDetails = User.builder()
                .username(studentNumber)
                .password("")
                .roles("USER") // 실제 프로젝트에서는 DB의 Role을 가져와 넣는 것이 좋습니다.
                .build();

        return new UsernamePasswordAuthenticationToken(userDetails, "", userDetails.getAuthorities());
    }
}
