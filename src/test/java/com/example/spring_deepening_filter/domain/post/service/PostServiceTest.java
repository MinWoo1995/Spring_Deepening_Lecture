package com.example.spring_deepening_filter.domain.post.service;

import com.example.spring_deepening_filter.common.entity.Post;
import com.example.spring_deepening_filter.common.entity.User;
import com.example.spring_deepening_filter.common.enums.UserRoleEnum;
import com.example.spring_deepening_filter.data.PostFixture;
import com.example.spring_deepening_filter.data.UserFixture;
import com.example.spring_deepening_filter.domain.post.model.dto.PostDto;
import com.example.spring_deepening_filter.domain.post.repository.PostRepository;
import com.example.spring_deepening_filter.domain.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import java.util.List;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock//가짜객체를
    private PostRepository postRepository;
    @Mock
    private UserRepository userRepository;
    @InjectMocks//PostService에 주입하였다~
    private PostService postService;

    public static String DEFAULT_USERNAME = "전민우";

    private User testUser;
    @BeforeEach
    void setUp() {
        testUser = UserFixture.createUserAdminRole();
    }

    //게시글 생성 단위 테스트 진행

    @Test
    @DisplayName("게시글 생성 성공 - 유요한 사용자와 내용이 주어졌을때 성공케이스")
    void creatPosts_success() {
        //given
//        User testUser = UserFixture.createUserAdminRole();
        Post testPost = PostFixture.createPost1();

        //ReflectionTestUtils.setField(testPost,"id",1L);

        when(userRepository.findByUsername(testUser.getUsername())).thenReturn(Optional.of(testUser));
        when(postRepository.save(any(Post.class))).thenReturn(testPost);
        //when
        PostDto result = postService.createPost(testUser.getUsername(), testPost.getContent());
        //then
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(testPost.getId());
        assertThat(result.getContent()).isEqualTo(testPost.getContent());
        assertThat(result.getUsername()).isEqualTo(testUser.getUsername());

        verify(postRepository, times(1)).save(any(Post.class));//해당 문이 1번 호출 되었는지 검사하는것
    }

    @Test
    @DisplayName("사용자 명으로 게시글 목록 조회 - 성공")
    void getPostsListByUsername_success() {

        //given
//        String username = "전민우";
//        User testUser = UserFixture.createUserAdminRole();

        List<Post> postList = List.of(
                PostFixture.createPost1(),
                PostFixture.createPost2()
        );
//        ReflectionTestUtils.setField(postList.get(0),"id",1L);
//        ReflectionTestUtils.setField(postList.get(1),"id",2L);

        testUser.getPosts().addAll(postList);

        when(userRepository.findByUsername(DEFAULT_USERNAME)).thenReturn(Optional.of(testUser));

        //when
        List<PostDto> result = postService.getPostListByUsername(DEFAULT_USERNAME);

        //then
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getUsername()).isEqualTo(UserFixture.DEFAULT_USERNAME);
        assertThat(result.get(0).getContent()).isEqualTo(PostFixture.DEFAULT_POST_CONTENT);
        assertThat(result.get(0).getId()).isEqualTo(1L);
        assertThat(result.get(1).getId()).isEqualTo(2L);

    }

    @Test
    @DisplayName("사용자 명으로 게시글 목록 조회 - 실패-사용자가 없는 경우")
    void getPostsListByUsername_fail() {
        //given
        when(userRepository.findByUsername(DEFAULT_USERNAME)).thenReturn(Optional.empty());
        //when&Then
        assertThatThrownBy(()->postService.getPostListByUsername(DEFAULT_USERNAME))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("등록된 사용자가 없습니다.");
    }

}