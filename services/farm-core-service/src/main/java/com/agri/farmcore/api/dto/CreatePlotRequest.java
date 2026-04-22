package com.agri.farmcore.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreatePlotRequest(
    @NotBlank String name,
    @NotNull @Min(1) Double areaAcres,
    @NotNull Long farmerId
) {
}
