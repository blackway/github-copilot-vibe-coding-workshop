package com.contoso.socialapp.controller;

import com.contoso.socialapp.dto.*;
import com.contoso.socialapp.entity.Comment;
import com.contoso.socialapp.entity.Post;
import com.contoso.socialapp.exception.ResourceNotFoundException;
import com.contoso.socialapp.repository.CommentRepository;
import com.contoso.socialapp.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/posts/{postId}/comments")
@RequiredArgsConstructor
public class CommentController {

    private final PostRepository postRepository;
    private final CommentRepository commentRepository;

    @GetMapping
    public ResponseEntity<List<CommentResponse>> getComments(@PathVariable String postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("지정된 ID의 게시물이 존재하지 않습니다"));
        
        List<Comment> comments = commentRepository.findByPostId(postId);
        List<CommentResponse> response = comments.stream()
                .map(this::toCommentResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<CommentResponse> createComment(
            @PathVariable String postId,
            @RequestBody CreateCommentRequest request) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("지정된 ID의 게시물이 존재하지 않습니다"));
        
        Comment comment = new Comment();
        comment.setId("comment-" + UUID.randomUUID());
        comment.setPost(post);
        comment.setUsername(request.getUsername());
        comment.setContent(request.getContent());
        
        Comment savedComment = commentRepository.save(comment);
        return ResponseEntity.status(HttpStatus.CREATED).body(toCommentResponse(savedComment));
    }

    @GetMapping("/{commentId}")
    public ResponseEntity<CommentResponse> getCommentById(
            @PathVariable String postId,
            @PathVariable String commentId) {
        Comment comment = commentRepository.findByIdAndPostId(commentId, postId)
                .orElseThrow(() -> new ResourceNotFoundException("지정된 ID의 댓글이 존재하지 않습니다"));
        return ResponseEntity.ok(toCommentResponse(comment));
    }

    @PatchMapping("/{commentId}")
    public ResponseEntity<CommentResponse> updateComment(
            @PathVariable String postId,
            @PathVariable String commentId,
            @RequestBody UpdateCommentRequest request) {
        Comment comment = commentRepository.findByIdAndPostId(commentId, postId)
                .orElseThrow(() -> new ResourceNotFoundException("지정된 ID의 댓글이 존재하지 않습니다"));
        
        comment.setUsername(request.getUsername());
        comment.setContent(request.getContent());
        
        Comment updatedComment = commentRepository.save(comment);
        return ResponseEntity.ok(toCommentResponse(updatedComment));
    }

    @DeleteMapping("/{commentId}")
    public ResponseEntity<Void> deleteComment(
            @PathVariable String postId,
            @PathVariable String commentId) {
        Comment comment = commentRepository.findByIdAndPostId(commentId, postId)
                .orElseThrow(() -> new ResourceNotFoundException("지정된 ID의 댓글이 존재하지 않습니다"));
        
        commentRepository.delete(comment);
        return ResponseEntity.noContent().build();
    }

    private CommentResponse toCommentResponse(Comment comment) {
        return CommentResponse.builder()
                .id(comment.getId())
                .postId(comment.getPost().getId())
                .username(comment.getUsername())
                .content(comment.getContent())
                .createdAt(comment.getCreatedAt())
                .updatedAt(comment.getUpdatedAt())
                .build();
    }
}
