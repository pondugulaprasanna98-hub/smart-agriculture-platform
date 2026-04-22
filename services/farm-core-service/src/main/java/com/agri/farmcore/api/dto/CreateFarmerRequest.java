package com.agri.farmcore.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CreateFarmerRequest(
    @NotBlank String name,
    @NotBlank @Pattern(regexp = "^[0-9]{10,15}$") String phone
) {
}
