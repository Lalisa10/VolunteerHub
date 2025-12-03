package com.trucdnd.volunteerhub.event.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;

public record CreateEventRequest(
        @NotBlank String title,
        String description,
        @NotBlank String category,
        @NotBlank String location,
        @NotNull OffsetDateTime start_time,
        OffsetDateTime end_time
) {}
