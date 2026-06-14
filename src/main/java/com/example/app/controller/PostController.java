package com.example.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.app.entity.Post;
import com.example.app.repository.PostRepository;



@Controller
public class PostController {

    private final PostRepository postRepository;

    public PostController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @PostMapping("/post")
    public String savePost(@RequestParam String content,
                            RedirectAttributes redirectAttributes) {

        Post post = new Post();

        post.setUserId(1L);
        post.setContent(content);
        post.setLikes(0);

        postRepository.save(post);

        redirectAttributes.addFlashAttribute("message", "投稿しました！🐾");

        return "redirect:/";
    }
    
    @PostMapping("/post/delete/{id}")
    public String deletePost(@PathVariable Long id) {

        postRepository.deleteById(id);

        return "redirect:/";
    }
    
    @PostMapping("/post/like/{id}")
    public String likePost(@PathVariable Long id) {

        Post post = postRepository.findById(id).orElse(null);

        if (post != null) {
            post.setLikes(post.getLikes() + 1);
            postRepository.save(post);
        }

        return "redirect:/";
    }
    
    @GetMapping("/")
    public String showPosts(Model model) {

        model.addAttribute("posts",
                postRepository.findAllByOrderByCreatedAtDesc());

        return "index";
    }
    
    
}