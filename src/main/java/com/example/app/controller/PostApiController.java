package com.example.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.app.entity.Post;
import com.example.app.repository.PostRepository;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class PostApiController {

    private final PostRepository postRepository;

    public PostApiController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @GetMapping("/posts")
    public List<Post> getPosts() {
        return postRepository.findAllByOrderByCreatedAtDesc();
    }

    
    
    @PostMapping("/posts")
    public Post createPost(@RequestBody Post post) {

        System.out.println("===== POSTきた =====");
        System.out.println(post.getContent());

        post.setUserId(1L); // ←追加
        post.setLikes(0);
        

        return postRepository.save(post);
    }
    @PostMapping("/posts/{id}/like")
    public Post likePost(@PathVariable Long id) {

        Post post = postRepository.findById(id).orElse(null);

        if (post != null) {
            post.setLikes(post.getLikes() + 1);
            return postRepository.save(post);
        }

        return null;
    }
    
    @DeleteMapping("/posts/{id}")
    public void deletePost(@PathVariable Long id) {
        postRepository.deleteById(id);
    }

    @GetMapping("/posts/{id}")
    public Post getPost(@PathVariable Long id) {
        return postRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("post not found"));
    }
    
    @PutMapping("/posts/{id}")
    public Post updatePost(@PathVariable Long id, @RequestBody Post req) {
        Post post = postRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("not found"));

        post.setContent(req.getContent());
        post.setUpdatedAt(java.time.LocalDateTime.now());

        return postRepository.save(post);
    }
}