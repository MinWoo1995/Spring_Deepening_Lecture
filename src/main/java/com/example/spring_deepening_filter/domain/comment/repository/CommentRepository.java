package com.example.spring_deepening_filter.domain.comment.repository;

import com.example.spring_deepening_filter.common.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}
