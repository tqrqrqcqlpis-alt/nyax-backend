package com.example.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.app.entity.Post;

public interface PostRepository extends JpaRepository<Post, Long> {
	
	List<Post> findAllByOrderByCreatedAtDesc();


}