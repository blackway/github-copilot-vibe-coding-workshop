package com.contoso.socialapp.controller;

import com.contoso.socialapp.dto.LikeRequest;
import com.contoso.socialapp.dto.LikeResponse;
import com.contoso.socialapp.entity.Like;
import com.contoso.socialapp.entity.Post;
import com.contoso.socialapp.exception.BadRequestException;
import com.contoso.socialapp.exception.ResourceNotFoundException;
import com.contoso.socialapp.repository.LikeRepository;
import com.contoso.socialapp.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts/{postId}/likes")
@RequiredArgsConstructor
public class LikeController {

    private final PostRepository postRepository;
    private final LikeRepository likeRepository;

    @PostMapping
    public ResponseEntity<LikeResponse> likePost(
            @PathVariable String postId,
            @RequestBody LikeRequest request) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("지정된 ID의 게시물이 존재하지 않습니다"));
        
        if (likeRepository.existsByPostAndUsername(post, request.getUsername())) {
            throw new BadRequestException("이미 좋아요를 눌렀습니다");
        }
        
        Like like = new Like();
        like.setPost(post);
        like.setUsername(request.getUsername());
        
        Like savedLike = likeRepository.save(like);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(toLikeResponse(savedLike));
    }

    @DeleteMapping
    public ResponseEntity<Void> unlikePost(
            @PathVariable String postId,
            @RequestParam String username) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("지정된 ID의 게시물이 존재하지 않습니다"));
        
        Like like = likeRepository.findByPostAndUsername(post, username)
                .orElseThrow(() -> new ResourceNotFoundException("좋아요를 찾을 수 없습니다"));
        
        likeRepository.delete(like);
        return ResponseEntity.noContent().build();
    }

    private LikeResponse toLikeResponse(Like like) {
        return LikeResponse.builder()
                .postId(like.getPost().getId())
                .username(like.getUsername())
                .createdAt(like.getCreatedAt())
                .build();
    }
}
