package com.informdemo.dto;

import jakarta.validation.constraints.*;

public record UserRequest(
    @NotBlank @Size(max = 100) String firstName,
    @NotBlank @Size(max = 100) String lastName,
    @NotBlank @Email @Size(max = 150) String email,
    @Size(max = 20) String phone,
    @NotNull @Min(1) @Max(120) Integer age,
    @Size(max = 255) String address
) {}
