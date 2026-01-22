package com.example.spring_deepening_filter.user.controller;

import com.example.spring_deepening_filter.common.utils.JwtUtil;
import com.example.spring_deepening_filter.user.model.request.LoginRequest;
import com.example.spring_deepening_filter.user.model.response.LoginResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/user")
@Slf4j //로그 활성화
public class UserController {

    private final JwtUtil jwtUtil;

    @GetMapping("/get")
    public String getUserInfo(HttpServletRequest request) {
        String username = (String) request.getAttribute("username");
        log.info(username);
        return username;
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request){
        String token = jwtUtil.generateToken(request.getUsername());
        return ResponseEntity.ok(new LoginResponse(token));
    }

    @GetMapping("/validate")
    public ResponseEntity<Boolean> checkValidate(HttpServletRequest request) {
        String authorization = request.getHeader("Authorization");
        String jwt = authorization.substring(7);//토큰 앞에 Bearer를 제외한 나머지 토큰 값만 가져오기
        Boolean validate = jwtUtil.validateToken(jwt);
        return ResponseEntity.ok(validate);
    }

    @GetMapping("/username")
    public ResponseEntity<String> getUsername(HttpServletRequest request) {
        String authorization = request.getHeader("Authorization");
        String jwt = authorization.substring(7);//토큰 앞에 Bearer를 제외한 나머지 토큰 값만 가져오기
        String uername = jwtUtil.extractUsername(jwt);
        return ResponseEntity.ok(uername);
    }
}
