package com.example.spring_deepening_filter.domain.comment.model.dto;

import com.example.spring_deepening_filter.common.entity.Comment;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CommentDto {

    private long commentId;
    private String content;
    private long postId;

    public static CommentDto from(Comment comment){
        return new CommentDto(comment.getId(),comment.getContent(),comment.getPost().getId());
    }
}
