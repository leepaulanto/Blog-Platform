package com.iplus.blogPlatform.controller;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.iplus.blogPlatform.entity.User;
import com.iplus.blogPlatform.service.UserService;

@Controller
public class UserController {
    @Autowired
    private UserService userService;
 
    @GetMapping("/")
    public String showHomePage() {
        return "redirect:/posts";
    }
    
    
    @GetMapping("/signup")
    public String signup() {
        return "signup";
    }

    @PostMapping("/register")
    public String register(User user) {
        userService.save(user);
        return "redirect:/login";
    }
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
