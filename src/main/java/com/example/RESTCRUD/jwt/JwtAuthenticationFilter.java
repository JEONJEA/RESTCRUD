package com.example.RESTCRUD.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider jwtTokenProvider;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
        throws ServletException, IOException {

        // 1. 헤더에서 토큰을 추출(Authorization : Bearer 토큰값)
        String token = resolveToken(request);

        // 2. 토큰이 있고 유효하다면 인증 정보 설정
        if(token != null && jwtTokenProvider.validateToken(token)) {
            String studentNumber = jwtTokenProvider.getStudentNumber(token);

            // 3. 토큰에서 사용자 정보(학번)를 가져옵니다.
            Authentication auth = jwtTokenProvider.getAuthentication(token);
            // 4. 스프링 시큐리티의 '인증 바구니'에 이 사람을 담아둡니다.
            SecurityContextHolder.getContext().setAuthentication(auth);
        }

        // 3. 다음 필터로 진행
        filterChain.doFilter(request, response);
    }

    private String resolveToken(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }

        return null;
    }
}
