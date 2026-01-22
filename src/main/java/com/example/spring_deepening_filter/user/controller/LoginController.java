package com.example.spring_deepening_filter.user.controller;

import com.example.spring_deepening_filter.user.model.request.LoginRequest;
import com.example.spring_deepening_filter.user.model.response.LoginResponse;
import com.example.spring_deepening_filter.user.repository.UserRepository;
import com.example.spring_deepening_filter.user.service.UserService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Getter
@RequiredArgsConstructor
@RequestMapping("/api/login")
@RestController
public class LoginController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request){
        String token = userService.login(request);

        return ResponseEntity.ok(new LoginResponse(token));
    }

}
