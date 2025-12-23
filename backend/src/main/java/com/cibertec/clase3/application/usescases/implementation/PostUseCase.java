package com.cibertec.clase3.application.usescases.implementation;

import com.cibertec.clase3.application.usescases.dto.request.PostRequest;
import com.cibertec.clase3.application.usescases.dto.response.PostResponse;
import com.cibertec.clase3.application.usescases.interfaces.IPostUseCase;
import com.cibertec.clase3.domain.services.interfaces.IPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PostUseCase implements IPostUseCase {
    private final IPostService postService;

    @Override
    public List<PostResponse> listPublicPosts() {
        return postService.listPublicPosts();
    }

    @Override
    public PostResponse getPublicPost(Long postId) {
        return postService.getPublicPost(postId);
    }

    @Override
    public List<PostResponse> listUserPosts(String username) {
        return postService.listUserPosts(username);
    }

    @Override
    public PostResponse createPost(String username, PostRequest request) {
        return postService.createPost(username, request);
    }

    @Override
    public PostResponse updatePost(String username, Long postId, PostRequest request) {
        return postService.updatePost(username, postId, request);
    }

    @Override
    public void deletePost(String username, Long postId) {
        postService.deletePost(username, postId);
    }

    @Override
    public PostResponse likePost(String username, Long postId) {
        return postService.likePost(username, postId);
    }
}
