package com.furat.task.mapper;

import com.furat.task.domain.CreateTaskRequest;
import com.furat.task.domain.dto.CreateTaskRequestDto;
import com.furat.task.domain.dto.TaskDto;
import com.furat.task.domain.entity.Task;

public interface TaskMapper {

    CreateTaskRequest fromDto(CreateTaskRequestDto dto);
    TaskDto toDto(Task task);
}
