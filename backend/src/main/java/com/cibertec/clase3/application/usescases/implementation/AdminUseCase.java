package com.cibertec.clase3.application.usescases.implementation;

import com.cibertec.clase3.application.usescases.dto.response.PostResponse;
import com.cibertec.clase3.application.usescases.dto.response.UserResponse;
import com.cibertec.clase3.application.usescases.interfaces.IAdminUseCase;
import com.cibertec.clase3.domain.services.interfaces.IAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class AdminUseCase implements IAdminUseCase {
    private final IAdminService adminService;

    @Override
    public List<UserResponse> listUsers() {
        return adminService.listUsers();
    }

    @Override
    public List<PostResponse> listAllPosts() {
        return adminService.listAllPosts();
    }

    @Override
    public void deletePost(Long postId) {
        adminService.deletePost(postId);
    }
}
