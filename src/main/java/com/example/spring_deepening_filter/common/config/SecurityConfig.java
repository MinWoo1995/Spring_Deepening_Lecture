package com.example.spring_deepening_filter.common.config;

import com.example.spring_deepening_filter.common.filter.JwtFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.servletapi.SecurityContextHolderAwareRequestFilter;

@Configuration
@RequiredArgsConstructor
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfig {
    private final JwtFilter jwtFilter;
    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {return new BCryptPasswordEncoder();}//사용법대로 추가
    //튜너님도 모름 그냥 메뉴얼데로 사용하는거임

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                .csrf(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .addFilterBefore(jwtFilter, SecurityContextHolderAwareRequestFilter.class)
                .authorizeHttpRequests(auth->auth
                        .requestMatchers("/api/login").permitAll()
                        .requestMatchers("/api/user/get").permitAll()
                        .requestMatchers("/api/user/username").permitAll()
                        .requestMatchers("/api/user/validate").permitAll()
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")//admin/아래 모든 URL은 ADMIN이라는 Role을 가지고 있어야한다
                        .requestMatchers("/api/normal/**").hasRole("NORMAL")//admin/아래 모든 URL은 ADMIN이라는 Role을 가지고 있어야한다
                        .requestMatchers("/api/user/**").permitAll()
                        .requestMatchers("/api/user/**").permitAll()
                        .requestMatchers("/api/comment/**").permitAll()
                        .anyRequest().authenticated()//위에 URL을 제외하고 모두 인가를 허락해 줘라
                )
                .build();
    }
}
