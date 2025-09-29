package com.iplus.blogPlatform.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.iplus.blogPlatform.entity.Post;

public interface PostRepository extends JpaRepository<Post, Long>{
    @Query("SELECT p FROM Post p LEFT JOIN FETCH p.user LEFT JOIN FETCH p.comments WHERE p.id = :id")
    Optional<Post> findByIdWithUserAndComments(@Param("id") Long id);
}
