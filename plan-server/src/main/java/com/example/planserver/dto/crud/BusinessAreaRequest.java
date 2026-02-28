package com.example.planserver.dto.crud;

import jakarta.validation.constraints.NotBlank;

public record BusinessAreaRequest(@NotBlank String name) {}
