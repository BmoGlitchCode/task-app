package com.furat.task.mapper.impl;

import com.furat.task.domain.CreateTaskRequest;
import com.furat.task.domain.UpdateTaskRequest;
import com.furat.task.domain.dto.CreateTaskRequestDto;
import com.furat.task.domain.dto.TaskDto;
import com.furat.task.domain.dto.UpdateTaskRequestDto;
import com.furat.task.domain.entity.Task;
import com.furat.task.mapper.TaskMapper;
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
