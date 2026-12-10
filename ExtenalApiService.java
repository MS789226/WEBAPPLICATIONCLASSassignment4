package com.example.restclientdemo.service;

import com.example.restclientdemo.model.Comment;
import com.example.restclientdemo.model.Post;
import com.example.restclientdemo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class ExternalApiService {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    @Autowired
    public ExternalApiService(RestTemplate restTemplate,
                            @Value("${external.api.base-url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<Post> getAllPosts() {
        String url = baseUrl + "/posts";
        ResponseEntity<Post[]> response = restTemplate.getForEntity(url, Post[].class);
        return Arrays.asList(response.getBody());
    }

    public Post getPostById(Long id) {
        String url = baseUrl + "/posts/{id}";
        return restTemplate.getForObject(url, Post.class, id);
    }

    public List<Comment> getCommentsByPostId(Long postId) {
        String url = baseUrl + "/posts/{postId}/comments";
        ResponseEntity<Comment[]> response = restTemplate.getForEntity(url, Comment[].class, postId);
        return Arrays.asList(response.getBody());
    }

    public List<User> getAllUsers() {
        String url = baseUrl + "/users";
        ResponseEntity<User[]> response = restTemplate.getForEntity(url, User[].class);
        return Arrays.asList(response.getBody());
    }

    public User getUserById(Long id) {
        String url = baseUrl + "/users/{id}";
        return restTemplate.getForObject(url, User.class, id);
    }
}