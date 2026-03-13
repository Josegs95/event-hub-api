package com.example.event_hub_api.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRegistrationRequest(
        @NotBlank @Email String email,
        @NotBlank String password,
        String fullName
) {}
