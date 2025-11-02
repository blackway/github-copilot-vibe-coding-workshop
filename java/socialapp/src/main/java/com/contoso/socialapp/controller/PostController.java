package com.contoso.socialapp.controller;

import com.contoso.socialapp.dto.*;
import com.contoso.socialapp.entity.Post;
import com.contoso.socialapp.exception.ResourceNotFoundException;
import com.contoso.socialapp.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostRepository postRepository;

    @GetMapping
    public ResponseEntity<List<PostResponse>> getPosts() {
        List<Post> posts = postRepository.findAll();
        List<PostResponse> response = posts.stream()
                .map(this::toPostResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<PostResponse> createPost(@RequestBody CreatePostRequest request) {
        Post post = new Post();
        post.setId("post-" + UUID.randomUUID());
        post.setUsername(request.getUsername());
        post.setContent(request.getContent());
        
        Post savedPost = postRepository.save(post);
        return ResponseEntity.status(HttpStatus.CREATED).body(toPostResponse(savedPost));
    }

    @GetMapping("/{postId}")
    public ResponseEntity<PostResponse> getPostById(@PathVariable String postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("지정된 ID의 게시물이 존재하지 않습니다"));
        return ResponseEntity.ok(toPostResponse(post));
    }

    @PatchMapping("/{postId}")
    public ResponseEntity<PostResponse> updatePost(
            @PathVariable String postId,
            @RequestBody UpdatePostRequest request) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("지정된 ID의 게시물이 존재하지 않습니다"));
        
        post.setUsername(request.getUsername());
        post.setContent(request.getContent());
        
        Post updatedPost = postRepository.save(post);
        return ResponseEntity.ok(toPostResponse(updatedPost));
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<Void> deletePost(@PathVariable String postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("지정된 ID의 게시물이 존재하지 않습니다"));
        
        postRepository.delete(post);
        return ResponseEntity.noContent().build();
    }

    private PostResponse toPostResponse(Post post) {
        return PostResponse.builder()
                .id(post.getId())
                .username(post.getUsername())
                .content(post.getContent())
                .createdAt(post.getCreatedAt())
                .updatedAt(post.getUpdatedAt())
                .likesCount(post.getLikes().size())
                .commentsCount(post.getComments().size())
                .build();
    }
}
