package com.example.spring_deepening_filter;

import com.example.spring_deepening_filter.common.entity.User;
import com.example.spring_deepening_filter.common.enums.UserRoleEnum;
import com.example.spring_deepening_filter.user.repository.UserRepository;
import com.example.spring_deepening_filter.user.service.UserService;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class initData {
    private final PasswordEncoder passwordEncoder;
    private final UserService userService;

    @PostConstruct
    @Transactional
    public void init() {
        List<User> userList =
        List.of(
                new User("전민우",passwordEncoder.encode("1234"),"user1@naver.com", UserRoleEnum.ADMIN),
                new User("민우전",passwordEncoder.encode("1234"),"user2@naver.com",UserRoleEnum.NORMAL)
        );
        for(User user:userList){
            userService.save(user);
        }
    }
}
