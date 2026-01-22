package com.example.spring_deepening_filter.user.repository;

import com.example.spring_deepening_filter.common.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//여기서 User는 SpringSecurity에서 제공하는 User가 아니고, common에 정의한 User를 import 해야한다
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
