package com.trucdnd.volunteerhub.user.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateUserRequest(
    @NotBlank String fullName,
    @NotBlank String password
) {}
