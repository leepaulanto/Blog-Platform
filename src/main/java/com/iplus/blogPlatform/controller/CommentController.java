package com.iplus.blogPlatform.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;

import com.iplus.blogPlatform.entity.Comment;
import com.iplus.blogPlatform.entity.Post;
import com.iplus.blogPlatform.service.CommentService;
import com.iplus.blogPlatform.service.PostService;
import com.iplus.blogPlatform.service.UserService;

@Controller
@RequestMapping("/comments")
public class CommentController {
    @Autowired
    private CommentService commentService;
    
    @Autowired
    private PostService postService;

    @Autowired
    private UserService userService;

    @PostMapping
    public String saveComment(@RequestParam("postId") Long postId, @RequestParam("content") String content, @RequestParam(name="username", required = false) String username) {
        Post post = postService.findById(postId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid post Id:" + postId));
        Comment comment = new Comment();
        comment.setPost(post);
        comment.setContent(content);
        if (username != null && !username.isEmpty()) {
            comment.setUser(userService.findByUsername(username));
        }
        commentService.save(comment);
        return "redirect:/posts/" + postId;
    }

    @GetMapping("/delete/{id}")
    public String deleteComment(@PathVariable Long id, @RequestParam("postId") Long postId) {
        commentService.deleteById(id);
        return "redirect:/posts/" + postId;
    }
}
