package com.agri.farmcore.api.dto;

import com.agri.farmcore.model.FarmTask.TaskStatus;
import java.time.LocalDate;

public record TaskResponse(
    Long id,
    String title,
    LocalDate dueDate,
    TaskStatus status,
    Long plotId
) {
}
