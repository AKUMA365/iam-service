package com.akuma365.fearcorestudios.iamjwtservice.controller;

import com.akuma365.fearcorestudios.iamjwtservice.service.CommentService;
import com.akuma365.fearcorestudios.iamjwtservice.service.impl.SecondCommentServiceImpl;
import org.apache.tomcat.util.threads.RetryableQueue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/comments")
public class CommentController {

    private CommentService commentService;

    @Autowired
    public void setCommentService(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/create")
    public ResponseEntity<String> addComment(@RequestBody Map<String, Object> requestBody) {
        String content =  (String) requestBody.get("content");
        commentService.createComment(content);

        return new ResponseEntity<>("Comment added: " + content, HttpStatus.OK);
    };

    @PostMapping("/switchService")
    public ResponseEntity<String> switchToSecondService(@RequestBody Map<String, Object> requestBody) {
        this.commentService = new SecondCommentServiceImpl();

        String content =  (String) requestBody.get("content");
        commentService.createComment(content);

        return new ResponseEntity<>("Switch to SecondCommentService and added: " + content, HttpStatus.OK);
    };
}
