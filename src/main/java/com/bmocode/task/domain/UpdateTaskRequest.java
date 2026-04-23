package com.bmocode.task.domain;

import com.bmocode.task.domain.entity.TaskPriority;
import com.bmocode.task.domain.entity.TaskStatus;

import java.time.LocalDate;
import java.util.UUID;

public record UpdateTaskRequest(
        UUID id,
        String title,
        String description,
        LocalDate dueDate,
        TaskPriority priority,
        TaskStatus status
) {

}
