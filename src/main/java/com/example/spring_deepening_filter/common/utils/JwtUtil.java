package com.example.spring_deepening_filter.common.utils;

import com.example.spring_deepening_filter.common.enums.UserRoleEnum;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import java.util.Date;
import javax.crypto.SecretKey;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j(topic = "JwtUtil")
@Component
public class JwtUtil {

    public static final String BEARER_PREFIX = "Bearer ";
    private static final long TOKEN_TIME = 60 * 60 * 1000L; // 60분
    @Value("${jwt.secret.key}") // application.yml 에 있는 key 가져옴
    private String secretKeyString;
    private SecretKey key;
    private JwtParser parser;
    /*
     * 빈 초기화 메서드
     * @PostConstruct 어플리케이션 실행 될 때 가장 먼저 실행 되게 하는 어노테이션
     */
    @PostConstruct
    public void init() {//공식문서에서 제시하는 문법 그대로 작성하는 부분
        byte[] bytes = Decoders.BASE64.decode(secretKeyString);
        this.key = Keys.hmacShaKeyFor(bytes);
        this.parser = Jwts.parser()
                .verifyWith(this.key)
                .build();
    }
    // 토큰 생성
    public String generateToken(String username, UserRoleEnum role) {
        Date now = new Date();
        return BEARER_PREFIX + Jwts.builder()//Jwts에 있는 builder()메서드를 통해 토큰을 생성
                //아래는 builder() 토큰에 생성하는데 필요한 내용들
                .claim("username", username)
                .claim("auth", role)
                .claim("email", "asdasdasd@sadasdsa.com")//.claim 하고 추가 하고 싶은 내용을 계속 추가할수있음
                .issuedAt(now)//발행시간
                .expiration(new Date(now.getTime() + TOKEN_TIME))//만료시간 (TOKEN_TIME)<-위에서 1시간으로 셋팅함
                .signWith(key, Jwts.SIG.HS256)//(어떤암호키를key, 어떤알고리즘으로Jwts.SIG.HS256) 셋팅할것인지
                .compact();
    }
    // 토큰 검증
    public boolean validateToken(String token) {
        if (token == null || token.isBlank()) return false;
        try {
            parser.parseSignedClaims(token);//유효성 검증
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            // 개별 예외 분리 없음: 서명/형식/만료 등 모든 실패를 한 번에 처리
            log.debug("Invalid JWT: {}", e.toString());
            return false;
        }
    }
    // 토큰 복호화
    private Claims extractAllClaims(String token) {
        return parser.parseSignedClaims(token).getPayload();//토큰안에 암호화시 넣은 내용 claim 내용을 가져와라
    }
    public String extractUsername(String token) {
        return extractAllClaims(token).get("username", String.class);
    }
    public String extractEmail(String token) {//이런식으로 특정값을 가져올때 메서드를 만들어 가져오면됨
        return extractAllClaims(token).get("email", String.class);
    }
    public String extractRole(String token) {
        return extractAllClaims(token).get("auth", String.class);
    }
}
