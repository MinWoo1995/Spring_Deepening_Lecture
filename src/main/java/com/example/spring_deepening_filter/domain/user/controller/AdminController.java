package com.example.spring_deepening_filter.domain.user.controller;

import io.jsonwebtoken.Jwt;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@Slf4j
public class AdminController {
    @GetMapping("/get")
    public String getAdminInfo(@AuthenticationPrincipal User user) {
        log.info(user.getUsername());
        return "관리자 권한 페이지에 접속 성공";
    }
}
