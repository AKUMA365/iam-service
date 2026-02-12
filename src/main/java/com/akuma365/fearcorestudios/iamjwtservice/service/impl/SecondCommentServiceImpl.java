package com.akuma365.fearcorestudios.iamjwtservice.service.impl;

import com.akuma365.fearcorestudios.iamjwtservice.service.CommentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service("advancedCommentService")
public class SecondCommentServiceImpl  implements CommentService {

    private final List<String> comments = new ArrayList<>();

    @Override
    public void createComment(String commentContent) {
        String advancedComment = "[" + LocalDateTime.now() + "]" + commentContent.toUpperCase();
        comments.add(commentContent);

        System.out.println("Advenced comment created: " + advancedComment);
    }

}
