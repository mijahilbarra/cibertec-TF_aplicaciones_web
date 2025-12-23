package com.cibertec.clase3.domain.services.interfaces;

import com.cibertec.clase3.application.usescases.dto.response.PostResponse;
import com.cibertec.clase3.application.usescases.dto.response.UserResponse;

import java.util.List;

public interface IAdminService {
    List<UserResponse> listUsers();

    List<PostResponse> listAllPosts();

    void deletePost(Long postId);
}
