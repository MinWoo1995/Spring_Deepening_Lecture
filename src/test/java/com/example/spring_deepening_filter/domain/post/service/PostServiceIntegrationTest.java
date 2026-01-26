package com.example.spring_deepening_filter.domain.post.service;

import com.example.spring_deepening_filter.common.entity.Post;
import com.example.spring_deepening_filter.common.entity.User;
import com.example.spring_deepening_filter.data.UserFixture;
import com.example.spring_deepening_filter.domain.post.model.dto.PostDto;
import com.example.spring_deepening_filter.domain.post.repository.PostRepository;
import com.example.spring_deepening_filter.domain.user.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest//통합테스트를 위한 어노테이션
@Transactional
class PostServiceIntegrationTest {
    @Autowired//실제객체를 가져오겠다
    private PostService postService;

    @Autowired//실제객체를 가져오겠다
    private UserRepository userRepository;

    @Autowired//실제객체를 가져오겠다
    private PostRepository postRepository;

    @Test
    @DisplayName("게시글 생성 통합 테스트-실제 DB에 저장 및 조회 검증")
    void createPost_통합테스트_success(){

        //given
        User user = UserFixture.createUserAdminRole();
        userRepository.save(user);
        //when
        PostDto result = postService.createPost(user.getUsername(),"테스트 게시글 입니다.");

        //then
        List<Post> savePostList = postRepository.findAll();

        assertThat(savePostList).hasSize(1);
        assertThat(savePostList.get(0).getUser().getUsername()).isEqualTo(user.getUsername());


    }

}