package com.example.spring_deepening_filter.common.config;

import com.example.spring_deepening_filter.common.interceptor.UserOwnerCheckInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
@Configuration
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {
    private final UserOwnerCheckInterceptor userOwnerCheckInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry regestry){
        regestry.addInterceptor(userOwnerCheckInterceptor)
                .addPathPatterns("/api/user/**/email");
    }
    //UserController에 @PutMapping("/{username}/email")가 실행 될때마다 userOwnerCheckInterceptor를 통과해라
}
