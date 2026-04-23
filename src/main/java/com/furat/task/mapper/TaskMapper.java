package com.furat.task.mapper;

import com.furat.task.domain.CreateTaskRequest;
import com.furat.task.domain.UpdateTaskRequest;
import com.furat.task.domain.dto.CreateTaskRequestDto;
import com.furat.task.domain.dto.TaskDto;
import com.furat.task.domain.dto.UpdateTaskRequestDto;
import com.furat.task.domain.entity.Task;

import java.util.UUID;

public interface TaskMapper {

    CreateTaskRequest fromDto(CreateTaskRequestDto dto);
    TaskDto toDto(Task task);
    UpdateTaskRequest fromDto(UUID id, UpdateTaskRequestDto dto);
}
