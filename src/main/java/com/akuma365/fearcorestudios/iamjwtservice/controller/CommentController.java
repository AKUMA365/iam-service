package com.akuma365.fearcorestudios.iamjwtservice.controller;

import com.akuma365.fearcorestudios.iamjwtservice.service.CommentService;
import com.akuma365.fearcorestudios.iamjwtservice.service.impl.CommentServiceImpl;
import com.akuma365.fearcorestudios.iamjwtservice.service.impl.SecondCommentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/comments")
public class CommentController {

    private final CommentService defaultCommentService;
    private final CommentService advancedCommentService;

    @Autowired
    public CommentController(
            CommentService defaultCommentService,
            @Qualifier("advancedCommentService") CommentService advancedCommentService) {
        this.defaultCommentService = defaultCommentService;
        this.advancedCommentService = advancedCommentService;
    }

    @PostMapping("/createDefault")
    public ResponseEntity<String> createDefaultComment(@RequestBody Map<String, Object> requestBody) {
        String content =  (String) requestBody.get("content");
        defaultCommentService.createComment(content);

        return new ResponseEntity<>("Comment added: " + content, HttpStatus.OK);
    };

    @PostMapping("/createAdvanced")
    public ResponseEntity<String> createAdvancedCommennt(@RequestBody Map<String, Object> requestBody) {
        String content =  (String) requestBody.get("content");
        advancedCommentService.createComment(content);

        return new ResponseEntity<>("Advanced comment added: " + content, HttpStatus.OK);
    };
}
