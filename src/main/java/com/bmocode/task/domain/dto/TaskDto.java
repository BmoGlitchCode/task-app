package com.bmocode.task.domain.dto;

import com.bmocode.task.domain.entity.TaskPriority;
import com.bmocode.task.domain.entity.TaskStatus;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

/**
 * DTO for {@link com.bmocode.task.domain.entity.Task}
 */
public record TaskDto(UUID id, String title, String description, LocalDate dueDate, TaskStatus status,
                      TaskPriority priority) implements Serializable {
}