package com.example.restclientdemo.controller;

import com.example.restclientdemo.model.Comment;
import com.example.restclientdemo.model.Post;
import com.example.restclientdemo.model.User;
import com.example.restclientdemo.service.ExternalApiService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {

    private static final Logger logger = LoggerFactory.getLogger(ApiController.class);

    private final ExternalApiService externalApiService;

    @Autowired
    public ApiController(ExternalApiService externalApiService) {
        this.externalApiService = externalApiService;
    }

    @GetMapping("/posts")
    public ResponseEntity<List<Post>> getAllPosts() {
        logger.info("Fetching all posts from external API");
        List<Post> posts = externalApiService.getAllPosts();
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/posts/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable Long id) {
        logger.info("Fetching post with id {} from external API", id);
        Post post = externalApiService.getPostById(id);
        return ResponseEntity.ok(post);
    }

    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<List<Comment>> getCommentsByPostId(@PathVariable Long postId) {
        logger.info("Fetching comments for post id {} from external API", postId);
        List<Comment> comments = externalApiService.getCommentsByPostId(postId);
        return ResponseEntity.ok(comments);
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        logger.info("Fetching all users from external API");
        List<User> users = externalApiService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        logger.info("Fetching user with id {} from external API", id);
        User user = externalApiService.getUserById(id);
        return ResponseEntity.ok(user);
    }
}