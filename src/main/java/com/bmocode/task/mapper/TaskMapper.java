package com.bmocode.task.mapper;

import com.bmocode.task.domain.CreateTaskRequest;
import com.bmocode.task.domain.UpdateTaskRequest;
import com.bmocode.task.domain.dto.CreateTaskRequestDto;
import com.bmocode.task.domain.dto.TaskDto;
import com.bmocode.task.domain.dto.UpdateTaskRequestDto;
import com.bmocode.task.domain.entity.Task;

import java.util.UUID;

public interface TaskMapper {

    CreateTaskRequest fromDto(CreateTaskRequestDto dto);
    TaskDto toDto(Task task);
    UpdateTaskRequest fromDto(UUID id, UpdateTaskRequestDto dto);
}
