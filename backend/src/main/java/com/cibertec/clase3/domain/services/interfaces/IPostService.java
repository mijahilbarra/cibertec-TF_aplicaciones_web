package com.cibertec.clase3.domain.services.interfaces;

import com.cibertec.clase3.application.usescases.dto.request.PostRequest;
import com.cibertec.clase3.application.usescases.dto.response.PostResponse;
import com.cibertec.clase3.application.usescases.dto.response.RankingPostResponse;
import com.cibertec.clase3.application.usescases.dto.response.RankingUserResponse;

import java.util.List;

public interface IPostService {
    List<PostResponse> listPublicPosts();

    PostResponse getPublicPost(Long postId);

    List<PostResponse> listUserPosts(String username);

    PostResponse createPost(String username, PostRequest request);

    PostResponse updatePost(String username, Long postId, PostRequest request);

    void deletePost(String username, Long postId);

    PostResponse likePost(String username, Long postId);

    List<RankingPostResponse> rankingByLikes();

    List<RankingUserResponse> rankingByUser();
}
