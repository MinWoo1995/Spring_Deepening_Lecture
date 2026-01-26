package com.example.spring_deepening_filter.domain.post.service;

import com.example.spring_deepening_filter.common.entity.Post;
import com.example.spring_deepening_filter.common.entity.User;
import com.example.spring_deepening_filter.domain.post.model.dto.PostDto;
import com.example.spring_deepening_filter.domain.post.model.dto.PostSummaryDto;
import com.example.spring_deepening_filter.domain.post.model.request.CreatePostRequest;
import com.example.spring_deepening_filter.domain.post.repository.PostRepository;
import com.example.spring_deepening_filter.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostDto createPost(String username, String content){
        User user = userRepository.findByUsername(username).orElseThrow(
                ()->new IllegalArgumentException("등록된 사용자가 없습니다.")
        );

        Post post = new Post(content, user);
        postRepository.save(post);
        return PostDto.from(post);
    }
//지연 로딩 ->실질적으로 사용할때 불러오는것
    //즉시로딩 ->User 조회시 관련 테이블도 한번에 로딩
    public List<PostDto> getPostListByUsername(String username){
        User user = userRepository.findByUsername(username).orElseThrow(
                ()->new IllegalArgumentException("등록된 사용자가 없습니다.")
        );
        List<Post> postList = user.getPosts();

        return postList.stream()
                .map(PostDto::from)
                .collect(Collectors.toList());
    }

    public List<PostSummaryDto> getPostSummaryListByUsername(String username){
//        User user = userRepository.findByUsername(username).orElseThrow(
//                ()->new IllegalArgumentException("등록된 유저가 없습니다.")
//        );
//        List<PostSummaryDto> result = new ArrayList<>();
//
//        //통상적으로 관련 데이터를 가져오는 것 한해서 1(Post)+N(n번의 쿼리수행)으로 표현
//        //User는 검증에 대한 부분으로 제외
//        for(Post post : user.getPosts()){
//            int commentCount = post.getComments().size();
//            result.add(new PostSummaryDto(post.getContent(), commentCount));
//        }

        //Fetch Join 방식
//        List<Post> postList = postRepository.findAllWithCommentsByUsername(username);
//
//        return postList.stream()
//                .map(post->new PostSummaryDto(post.getContent(),post.getComments().size()))
//                        .toList();

//        List<Post> postList = postRepository.findByUserUsername(username);
//
//        return postList.stream()
//                .map(post->new PostSummaryDto(post.getContent(),post.getComments().size()))
//                        .toList();

        List<PostSummaryDto> result = postRepository.findAllWithCommentsByUsername(username);
        return result;

    }
}
