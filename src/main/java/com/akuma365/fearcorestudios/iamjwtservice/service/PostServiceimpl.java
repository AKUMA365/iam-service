package com.akuma365.fearcorestudios.iamjwtservice.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PostServiceimpl implements PostService {

    private final List<String> posts = new ArrayList<>();

    @Override
    public void createPost(String postContent) {
        posts.add(postContent);
    }
}
