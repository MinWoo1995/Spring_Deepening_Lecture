package com.example.spring_deepening_filter.domain.comment.service;

import com.example.spring_deepening_filter.common.entity.Comment;
import com.example.spring_deepening_filter.common.entity.Post;
import com.example.spring_deepening_filter.domain.comment.model.dto.CommentDto;
import com.example.spring_deepening_filter.domain.comment.model.request.CreateCommentRequest;
import com.example.spring_deepening_filter.domain.post.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.spring_deepening_filter.domain.comment.repository.CommentRepository;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    public CommentDto createComment(Long postId, String content){
        Post post = postRepository.findById(postId).orElseThrow(
                ()->new IllegalArgumentException("Post Not Found")
        );

        Comment comment = new Comment(content, post);

        commentRepository.save(comment);
        return CommentDto.from(comment);
    }


}
