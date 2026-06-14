package com.example.app.controller;

import org.springframework.stereotype.Controller;

import com.example.app.repository.PostRepository;

@Controller
public class IndexController {

    private final PostRepository postRepository;

    public IndexController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    
}