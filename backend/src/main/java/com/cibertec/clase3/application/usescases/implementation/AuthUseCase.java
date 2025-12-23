package com.cibertec.clase3.application.usescases.implementation;

import com.cibertec.clase3.application.usescases.dto.request.LoginRequest;
import com.cibertec.clase3.application.usescases.dto.request.OAuthLoginRequest;
import com.cibertec.clase3.application.usescases.dto.request.RegisterRequest;
import com.cibertec.clase3.application.usescases.dto.response.AuthResponse;
import com.cibertec.clase3.application.usescases.interfaces.IAuthUseCase;
import com.cibertec.clase3.domain.services.interfaces.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthUseCase implements IAuthUseCase {
    private final IAuthService authService;

    @Override
    public AuthResponse register(RegisterRequest request) {
        return authService.register(request);
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        return authService.login(request);
    }

    @Override
    public AuthResponse oauthLogin(OAuthLoginRequest request) {
        return authService.oauthLogin(request);
    }
}
