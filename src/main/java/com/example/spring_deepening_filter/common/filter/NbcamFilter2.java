package com.example.spring_deepening_filter.common.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
@Order(2)//2개의 필터중에서 2번재로 실행되어라
public class NbcamFilter2 extends OncePerRequestFilter{
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        //요청이 들어올때 실행되는 부분
        //System.out.println("NbcamFilter2로 들어감");
        filterChain.doFilter(request,response);
        //요청이 나갈때 실행되는 부분
        //System.out.println("NbcamFilter2로 나감");
    }
}