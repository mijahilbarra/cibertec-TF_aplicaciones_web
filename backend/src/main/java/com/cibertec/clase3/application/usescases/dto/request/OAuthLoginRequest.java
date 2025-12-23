package com.cibertec.clase3.application.usescases.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OAuthLoginRequest {
    @NotBlank
    private String provider;

    @NotBlank
    @Email
    private String email;

    private String displayName;
}
