package com.example.spring_deepening_filter.common.utils;

import com.example.spring_deepening_filter.common.enums.UserRoleEnum;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static com.example.spring_deepening_filter.common.utils.JwtUtil.BEARER_PREFIX;
import static org.assertj.core.api.Assertions.assertThat;

class JwtUtilTest {

    //JwtUtil을 테스트 할거다

    private JwtUtil jwtUtil;
    private static final String SECRET_KEY = "asdlfkjewiofjlakgfnmlairkgngfjsdafkjhasdklfjhdsakfjhewalufhdskjafhsdlkfhasdlfkj";

    //JwtUtil을 초기화 시킬것이고,
    @BeforeEach
    void setUp() {
        jwtUtil = new JwtUtil();//초기화
        ReflectionTestUtils.setField(jwtUtil, "secretKeyString", SECRET_KEY);//다른 내용을 건드리지 않고, 객체에 임의값을 주입
        jwtUtil.init();

    }

    //Jwt 토큰 생성해주는 메서드
    @Test
    @DisplayName("JWT 토큰 생성시 username 과 role 정보가 정상적으로 포함이 되었는지 테스트")
    void generateToken_정상케이스() {
        //given
        String username = "김민우";
        UserRoleEnum role = UserRoleEnum.ADMIN;
        //when
        String jwtToken = jwtUtil.generateToken(username, role);
        String jwt = jwtToken.substring(BEARER_PREFIX.length());
        //then
        //1단계 jwtToken 시작이 BEARER로 시작을 하는지 검증
        assertThat(jwtToken).startsWith("Bearer ");
        JwtParser parser = (JwtParser) ReflectionTestUtils.getField(jwtUtil, "parser");
        //2단계 jwt 가 유효한지 검증을 할거다
        assert parser != null;
        Claims claims = parser.parseSignedClaims(jwt).getPayload();
        //test 코드는 언제나 서브이다
        //Main을 도와주는 보조 역할이기 때문에, Test를 위해 Main코드를 수정하는것은 절대 금지

        assertThat(claims.get("username",String.class)).isEqualTo(username);
        assertThat(claims.get("auth",String.class)).isEqualTo(role.name());

    }

    @Test
    @DisplayName("유효한 토큰인지 아닌지 검사 유효하면 true 반환 - 성공케이스")
    void validateToken_성공케이스(){
        //given
        String username = "김민우";
        UserRoleEnum role = UserRoleEnum.ADMIN;

        String token = jwtUtil.generateToken(username, role).substring(BEARER_PREFIX.length());
        //when
        boolean result = jwtUtil.validateToken(token);
        //then
        assertThat(result).isTrue();

    }

    @Test
    @DisplayName("유효한 토큰인지 아닌지 검사 유효하면 true 반환 - 실패케이스-잘못된 jwt 토큰 제공")
    void validateToken_실패케이스(){
        //given
        String token = "잘못된토큰";
        //when
        boolean result = jwtUtil.validateToken(token);
        //then
        assertThat(result).isFalse();

    }

}