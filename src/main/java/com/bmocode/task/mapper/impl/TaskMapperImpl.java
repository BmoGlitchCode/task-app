package com.bmocode.task.mapper.impl;

import com.bmocode.task.domain.CreateTaskRequest;
import com.bmocode.task.domain.UpdateTaskRequest;
import com.bmocode.task.domain.dto.CreateTaskRequestDto;
import com.bmocode.task.domain.dto.TaskDto;
import com.bmocode.task.domain.dto.UpdateTaskRequestDto;
import com.bmocode.task.domain.entity.Task;
import com.bmocode.task.mapper.TaskMapper;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class TaskMapperImpl implements TaskMapper {
    @Override
    public CreateTaskRequest fromDto(CreateTaskRequestDto dto) {
        return new CreateTaskRequest(
                dto.title(),
                dto.description(),
                dto.dueDate(),
                dto.priority()
        );
    }

    @Override
    public TaskDto toDto(Task task) {
        return new TaskDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                task.getStatus(),
                task.getPriority()
        );
    }

    @Override
    public UpdateTaskRequest fromDto(UUID id, UpdateTaskRequestDto dto) {
        return new UpdateTaskRequest(
                id,
                dto.title(),
                dto.description(),
                dto.dueDate(),
                dto.priority(),
                dto.status()
        );
    }
}
