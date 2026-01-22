package com.example.spring_deepening_filter.common.filter;

import com.example.spring_deepening_filter.common.enums.UserRoleEnum;
import com.example.spring_deepening_filter.common.utils.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
@Order(3)
public class JwtFilter extends OncePerRequestFilter{

    private final JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        //토큰을 발급 받는 로그인의 경우에는 토큰 검사를 하지 않아도 통과
        String requestURL = request.getRequestURI();
        if (requestURL.equals("/api/login")) {
            filterChain.doFilter(request, response);
            return;
        }
        //너 토큰 있어 없어?
        String authorization = request.getHeader("Authorization");//Authorization에 토큰이 있으니까

        if(authorization == null || !authorization.startsWith("Bearer ")) {
            log.info("JWT 토큰이 필요합니다.");
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "JWT 토큰이 필요합니다.");
            return;
        }

        //토큰이 있어? 그럼 그 토큰 유효해?
        String jwt = authorization.substring(7);//토큰 앞에 Bearer를 제외한 나머지 토큰 값만 가져오기
        if(!jwtUtil.validateToken(jwt)){
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("{\"error\":\"Unauthorized\"}");
        }

        //만약에 유효해 그럼 어떤정보를 가지고 있어?(토큰이 유효한 경우에)

        String username = jwtUtil.extractUsername(jwt);

        String auth = jwtUtil.extractRole(jwt);

        UserRoleEnum userRoleEnum = UserRoleEnum.valueOf(auth);

        //JWT토큰에서 복호화한 데이터 저장하여 전달하기

        //request.setAttribute("username",username);->Spring Security 방식에 맞는 방법으로 수정
        User user = new User(username, "", List.of(userRoleEnum::getRole));//Spring Security에서 사용하는 User객체를 import

        //인가처리
        //config.SecurityConfig에서 SecurityContextHolderAwareRequestFilter필요한 정보를 아래 코드가 넣어줌으로 인증 구현및 에러 해결
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities()));

        log.info(" 1번 : JwtFilter 인증 인가 성공 -> 다음단계로 넘어감");

        filterChain.doFilter(request,response);

        log.info(" 8번 : JwtFilter 통과 완료 후 postman에 전달 끝");

    }
}
