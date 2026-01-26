package com.example.spring_deepening_filter.common.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "comments")
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id")
    private Post post;

//    @OneToMany(mappedBy = "post", fetch = FetchType.LAZY)
//    private List<Comment> comments = new ArrayList<>();

    public Comment(String content, Post post) {
        this.content = content;
        this.post = post;
    }
}
