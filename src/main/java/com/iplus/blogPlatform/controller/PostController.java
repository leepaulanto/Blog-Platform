package com.iplus.blogPlatform.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.iplus.blogPlatform.entity.Comment;
import com.iplus.blogPlatform.entity.Post;
import com.iplus.blogPlatform.service.PostService;
import com.iplus.blogPlatform.service.UserService;




@Controller
@RequestMapping("/posts")
public class PostController {
    @Autowired
    private PostService postService;

    @Autowired
    private UserService userService;

    @GetMapping
    public String listPosts(Model model) {
        model.addAttribute("posts", postService.findAll());
        return "index";
    }

    @GetMapping("/new")
    public String createPostForm(Model model) {
        model.addAttribute("post", new Post());
        return "create_post";
    }

    @PostMapping
    public String savePost(Post post, @RequestParam String username) {
        post.setUser(userService.findByUsername(username));
        postService.save(post);
        return "redirect:/posts";
    }



    @GetMapping("/{id}")
    public String viewPost(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        // CHANGE this line to use the new service method
        Optional<Post> postOptional = postService.findByIdWithUserAndComments(id);

        if (postOptional.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Post not found!");
            return "redirect:/posts";
        }

        model.addAttribute("post", postOptional.get());
        model.addAttribute("comment", new Comment());
        return "post_details";
    }

    @GetMapping("/edit/{id}")
    public String editPostForm(@PathVariable Long id, Model model) {
        model.addAttribute("post", postService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid post Id:" + id)));
        return "edit_post";
    }

    @PostMapping("/{id}")
    public String updatePost(@PathVariable Long id, Post post) {
        post.setId(id);
        postService.save(post);
        return "redirect:/posts";
    }

    @GetMapping("/delete/{id}")
    public String deletePost(@PathVariable Long id) {
        postService.deleteById(id);
        return "redirect:/posts";
    }
}
