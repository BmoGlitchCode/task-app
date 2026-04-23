package com.bmocode.task.domain.dto;

import com.bmocode.task.domain.entity.TaskPriority;
import com.bmocode.task.domain.entity.TaskStatus;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

import java.io.Serializable;
import java.time.LocalDate;

public record UpdateTaskRequestDto(
        @NotBlank(message = ERROR_MESSAGE_TITLE_LENGTH) @Length(max = 255, message = ERROR_MESSAGE_TITLE_LENGTH) String title,
        @Length(max = 1000, message = ERROR_MESSAGE_DESCRIPTION_LENGTH) @Nullable String description,
        @FutureOrPresent(message = ERROR_MESSAGE_DUE_DATE) @Nullable LocalDate dueDate,
        @NotNull(message = ERROR_MESSAGE_PRIORITY) TaskPriority priority,
        @NotNull(message = ERROR_MESSAGE_STATUS) TaskStatus status) implements Serializable {
    private static final String ERROR_MESSAGE_TITLE_LENGTH = "Title length must be between 1 and 255 characters";
    private static final String ERROR_MESSAGE_DESCRIPTION_LENGTH = "Description length must be between 1 and 1000 characters";
    private static final String ERROR_MESSAGE_DUE_DATE = "Due date must be in the present or future";
    private static final String ERROR_MESSAGE_PRIORITY = "Priority must be in the present or future";
    private static final String ERROR_MESSAGE_STATUS = "Status must be in the present or future";

}
