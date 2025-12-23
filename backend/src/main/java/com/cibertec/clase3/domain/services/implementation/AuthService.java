package com.cibertec.clase3.domain.services.implementation;

import com.cibertec.clase3.application.usescases.dto.request.LoginRequest;
import com.cibertec.clase3.application.usescases.dto.request.OAuthLoginRequest;
import com.cibertec.clase3.application.usescases.dto.request.RegisterRequest;
import com.cibertec.clase3.application.usescases.dto.response.AuthResponse;
import com.cibertec.clase3.application.usescases.dto.response.UserResponse;
import com.cibertec.clase3.configuration.security.JWTAuthenticationConfig;
import com.cibertec.clase3.domain.services.interfaces.IAuthService;
import com.cibertec.clase3.infrastructure.database.dto.UserEntity;
import com.cibertec.clase3.infrastructure.database.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.Locale;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthService implements IAuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTAuthenticationConfig jwtAuthenticationConfig;
    private static final String ADMIN_EMAIL = "mijahilbarra@gmail.com";

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
        }
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already in use");
        }

        UserEntity user = new UserEntity();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setDisplayName(resolveDisplayName(request.getDisplayName(), request.getUsername()));
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setCreatedAt(Instant.now());

        UserEntity saved = userRepository.save(user);
        return buildAuthResponse(saved);
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        UserEntity user = userRepository.findByEmail(request.getLogin())
                .or(() -> userRepository.findByUsername(request.getLogin()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }

        return buildAuthResponse(user);
    }

    @Override
    public AuthResponse oauthLogin(OAuthLoginRequest request) {
        UserEntity user = userRepository.findByEmail(request.getEmail())
                .orElseGet(() -> createOAuthUser(request));
        return buildAuthResponse(user);
    }

    private UserEntity createOAuthUser(OAuthLoginRequest request) {
        UserEntity user = new UserEntity();
        String baseUsername = request.getEmail().split("@")[0].toLowerCase(Locale.US);
        user.setUsername(resolveUniqueUsername(baseUsername));
        user.setEmail(request.getEmail());
        user.setDisplayName(resolveDisplayName(request.getDisplayName(), user.getUsername()));
        user.setPasswordHash(passwordEncoder.encode(UUID.randomUUID().toString()));
        user.setCreatedAt(Instant.now());
        return userRepository.save(user);
    }

    private AuthResponse buildAuthResponse(UserEntity user) {
        return AuthResponse.builder()
                .token(jwtAuthenticationConfig.getJWTToken(user, isAdmin(user)))
                .user(toUserResponse(user))
                .build();
    }

    private UserResponse toUserResponse(UserEntity user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .displayName(user.getDisplayName())
                .build();
    }

    private String resolveDisplayName(String displayName, String fallback) {
        if (displayName == null || displayName.isBlank()) {
            return fallback;
        }
        return displayName;
    }

    private String resolveUniqueUsername(String baseUsername) {
        String candidate = baseUsername;
        int counter = 1;
        while (userRepository.existsByUsername(candidate)) {
            candidate = baseUsername + counter;
            counter++;
        }
        return candidate;
    }

    private boolean isAdmin(UserEntity user) {
        if (user.getEmail() == null) {
            return false;
        }
        return user.getEmail().trim().equalsIgnoreCase(ADMIN_EMAIL);
    }
}
