package com.akuma365.fearcorestudios.iamjwtservice.service.impl;

import com.akuma365.fearcorestudios.iamjwtservice.service.CommentService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    private final List<String> comments = new ArrayList<>();

    @Override
    public void createComment(String commentContent) {
        comments.add(commentContent);
    }
}
