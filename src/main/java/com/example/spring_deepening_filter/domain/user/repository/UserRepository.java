package com.example.spring_deepening_filter.domain.user.repository;

import com.example.spring_deepening_filter.common.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

//여기서 User는 SpringSecurity에서 제공하는 User가 아니고, common에 정의한 User를 import 해야한다
public interface UserRepository extends JpaRepository<User, Long> {
    @Query("SELECT u FROM User u WHERE u.username = :username")
    Optional<User> findByUsername(String username);

    @Modifying
    @Query("UPDATE User u SET u.email = :email WHERE u.username = :username")
    void updateUserEmailByEmail(@Param("username") String email,@Param("email") String username);

    @Modifying
    @Query("DELETE FROM User u WHERE u.username = :username")
    void deleteUserByJpql(@Param("username") String username);
}
