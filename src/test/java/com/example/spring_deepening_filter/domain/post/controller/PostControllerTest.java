package com.example.spring_deepening_filter.domain.post.controller;

import com.example.spring_deepening_filter.common.entity.User;
import com.example.spring_deepening_filter.common.utils.JwtUtil;
import com.example.spring_deepening_filter.data.UserFixture;
import com.example.spring_deepening_filter.domain.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static com.example.spring_deepening_filter.data.UserFixture.DEFAULT_USERNAME;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;



@SpringBootTest
@Transactional
@AutoConfigureMockMvc
class PostControllerTest {

    //우리가 지금까지 했던것 처럼 postman을 통해서 api를 호출하는 행위를 통합 테스트로 진행 할것임
    //postman을 통해서 HTTP통신을 보내는 것을 통합 테스트에서 진행

    @Autowired
    private MockMvc mockMvc;//포스트맨같은 객체를 선언
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UserRepository userRepository;

    private String token;


    @BeforeEach
    void setUp() {
        //filter를 통과
        //jwt 토큰이 있는지 없는지->있으면 그 토큰이 유효한지 검사
        //jwt 토큰을 만들어어 주고 통합테스트 에서 사용할 jwt 토큰을 생성
        //jwt 토큰을 만들기 위해 user가 필요
        //user를 생성하고 저장
        User user = UserFixture.createUserAdminRole();
        userRepository.save(user);
        token = jwtUtil.generateToken(user.getUsername(), user.getRoleEnum());
    }

    @Test
    @DisplayName("POST /api/post - 게시글 생성 요청 성공")
    void createPost_통합테스트_success() throws Exception {
        String requestBody = """
                {
                    "content": "통합테스트 입니다."
                }
                """;
        mockMvc.perform(post("/api/post")
                .contentType(MediaType.APPLICATION_JSON)
                .header("Authorization",token)
                .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").value("통합테스트 입니다."))
                .andExpect(jsonPath("$.username").value(DEFAULT_USERNAME));

    }


}