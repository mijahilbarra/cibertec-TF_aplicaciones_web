package com.cibertec.clase3.application.usescases.interfaces;

import com.cibertec.clase3.application.usescases.dto.request.LoginRequest;
import com.cibertec.clase3.application.usescases.dto.request.OAuthLoginRequest;
import com.cibertec.clase3.application.usescases.dto.request.RegisterRequest;
import com.cibertec.clase3.application.usescases.dto.response.AuthResponse;

public interface IAuthUseCase {
    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse oauthLogin(OAuthLoginRequest request);
}
