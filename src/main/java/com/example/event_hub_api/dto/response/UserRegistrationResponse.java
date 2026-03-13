package com.example.event_hub_api.dto.response;

import com.example.event_hub_api.enums.Role;

import java.time.LocalDateTime;

public record UserRegistrationResponse (
    Long id,
    String email,
    String fullName,
    Role role,
    LocalDateTime createAt
) {}
