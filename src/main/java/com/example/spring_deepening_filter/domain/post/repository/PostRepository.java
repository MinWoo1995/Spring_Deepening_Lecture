package com.example.spring_deepening_filter.domain.post.repository;

import com.example.spring_deepening_filter.common.entity.Post;
import com.example.spring_deepening_filter.domain.post.model.dto.PostSummaryDto;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PostRepository extends JpaRepository<Post,Long> {
//    @Query("SELECT p FROM Post p JOIN FETCH p.comments WHERE p.user.username = :username")
//    List<Post> findAllWithCommentsByUsername(@Param("username") String username);

    //DTO Projection 을 통한 최적화 방식
    @Query("""
            SELECT new com.example.spring_deepening_filter.domain.post.model.dto.PostSummaryDto(p.content,SIZE(p.comments)) 
                       FROM Post p 
                       WHERE p.user.username = :username
           """)
    List<PostSummaryDto> findAllWithCommentsByUsername(@Param("username") String username);

    @EntityGraph(attributePaths = {"user","comments"})
    List<Post> findByUserUsername(String username);

}

//디폴트 전역 설정은 지연로딩인데
//findAllWithCommentsByUsername 메서드를 호출하는 경우에만!!!!! 지연로딩이 아닌 즉시 로딩으로 가져온다!
