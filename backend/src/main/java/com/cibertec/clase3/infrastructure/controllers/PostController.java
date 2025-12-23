package com.cibertec.clase3.infrastructure.controllers;

import com.cibertec.clase3.application.usescases.dto.request.PostRequest;
import com.cibertec.clase3.application.usescases.dto.response.PostResponse;
import com.cibertec.clase3.application.usescases.interfaces.IPostUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {
    private final IPostUseCase postUseCase;

    @GetMapping("/public")
    public ResponseEntity<List<PostResponse>> listPublic() {
        return ResponseEntity.ok(postUseCase.listPublicPosts());
    }

    @GetMapping("/public/{id}")
    public ResponseEntity<PostResponse> getPublic(@PathVariable Long id) {
        return ResponseEntity.ok(postUseCase.getPublicPost(id));
    }

    @GetMapping
    public ResponseEntity<List<PostResponse>> listMine() {
        return ResponseEntity.ok(postUseCase.listUserPosts(getCurrentUsername()));
    }

    @PostMapping
    public ResponseEntity<PostResponse> create(@Valid @RequestBody PostRequest request) {
        PostResponse created = postUseCase.createPost(getCurrentUsername(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostResponse> update(@PathVariable Long id, @Valid @RequestBody PostRequest request) {
        return ResponseEntity.ok(postUseCase.updatePost(getCurrentUsername(), id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        postUseCase.deletePost(getCurrentUsername(), id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/like")
    public ResponseEntity<PostResponse> like(@PathVariable Long id) {
        return ResponseEntity.ok(postUseCase.likePost(getCurrentUsername(), id));
    }

    private String getCurrentUsername() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
