package com.iplus.blogPlatform.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iplus.blogPlatform.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long>{

}
