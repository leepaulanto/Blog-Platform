package com.iplus.blogPlatform.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.iplus.blogPlatform.entity.Post;
import com.iplus.blogPlatform.repository.PostRepository;

@Service
public class PostService {
    @Autowired
    private PostRepository postRepository;
    

    public List<Post> findAll() {
        return postRepository.findAll();
    }

    public Optional<Post> findById(Long id) {
        return postRepository.findById(id);
    }
    
    public Optional<Post> findByIdWithUserAndComments(Long id) {
        return postRepository.findByIdWithUserAndComments(id);
    }

    public void save(Post post) {
    	postRepository.save(post);
    }

    public void deleteById(Long id) {
    	postRepository.deleteById(id);
    }
}
