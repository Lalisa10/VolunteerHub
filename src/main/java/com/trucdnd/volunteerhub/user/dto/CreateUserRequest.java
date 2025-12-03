package com.trucdnd.volunteerhub.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreateUserRequest (
    @NotBlank String fullName,
    @Email @NotBlank String email,
    @NotBlank String password,
    @NotBlank String phoneNumber
) {}
