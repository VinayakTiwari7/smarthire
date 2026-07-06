package com.smarthire.dto;

import com.smarthire.model.Role;

public record AuthResponse(
        String token,
        String email,
        Role role
) {}