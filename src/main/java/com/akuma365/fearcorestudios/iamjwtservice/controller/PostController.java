package com.akuma365.fearcorestudios.iamjwtservice.controller;

import com.akuma365.fearcorestudios.iamjwtservice.service.impl.PostServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostServiceImpl postServiceimpl;

    @Autowired
    public PostController(PostServiceImpl postServiceimpl) {
        this.postServiceimpl = postServiceimpl;
    }

    @PostMapping("/create")
    public ResponseEntity<String> createPost(@RequestBody Map<String , Object> requestBody) {
        String title = (String) requestBody.get("title");
        String content = (String) requestBody.get("content");

        String postContent = "Title: " + title + "\n Content: " + content + "\n";

        postServiceimpl.createPost(postContent);

        return new ResponseEntity<>("Post created with title: " + title, HttpStatus.OK);
    }
}
