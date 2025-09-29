package com.iplus.blogPlatform.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iplus.blogPlatform.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
	User findByUsername(String username);
}
