package com.example.spring_deepening_filter.user.service;

import com.example.spring_deepening_filter.common.entity.User;
import com.example.spring_deepening_filter.common.utils.JwtUtil;
import com.example.spring_deepening_filter.user.model.request.LoginRequest;
import com.example.spring_deepening_filter.user.model.request.UpdateUserEmailRequest;
import com.example.spring_deepening_filter.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public User save(User user) {//common에 정의 한 User
        return userRepository.save(user);
    }

    public String login(LoginRequest request) {
        String username = request.getUsername();
        String password = request.getPassword();

        User user = userRepository.findByUsername(username).orElseThrow(
                ()->new IllegalArgumentException("등록된 사용자가 없습니다.")
        );

        if(!passwordEncoder.matches(password,user.getPassword())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }
        return jwtUtil.generateToken(user.getUsername(),user.getRoleEnum());
    }

    @Transactional
    public void updateUserEmail(String username, String email) {
        User user = userRepository.findByUsername(username).orElseThrow(
                ()->new IllegalArgumentException("등록된 사용자가 없습니다.")
        );
        user.updateEmail(email);
        userRepository.save(user);
    }

}
