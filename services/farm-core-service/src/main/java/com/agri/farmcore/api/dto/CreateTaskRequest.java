package com.agri.farmcore.api.dto;

import com.agri.farmcore.model.FarmTask.TaskStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record CreateTaskRequest(
    @NotBlank String title,
    @NotNull @FutureOrPresent LocalDate dueDate,
    @NotNull TaskStatus status,
    @NotNull Long plotId
) {
}
