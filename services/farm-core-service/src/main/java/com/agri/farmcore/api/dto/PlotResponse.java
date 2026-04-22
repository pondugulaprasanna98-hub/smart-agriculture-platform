package com.agri.farmcore.api.dto;

public record PlotResponse(
    Long id,
    String name,
    Double areaAcres,
    Long farmerId
) {
}
