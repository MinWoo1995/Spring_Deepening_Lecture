package com.example.spring_deepening_filter.domain.comment.controller;

import com.example.spring_deepening_filter.domain.comment.model.dto.CommentDto;
import com.example.spring_deepening_filter.domain.comment.model.request.CreateCommentRequest;
import com.example.spring_deepening_filter.domain.comment.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/comment")
public class CommentController {

    private final CommentService commentService;
    @PostMapping("/{postId}")
    public ResponseEntity<CommentDto> createComment(@PathVariable long postId, @RequestBody CreateCommentRequest request){
        return ResponseEntity.ok(commentService.createComment(postId, request.getContent()));
    }
}

