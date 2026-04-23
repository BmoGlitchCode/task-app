package com.furat.task.service;

import com.furat.task.domain.CreateTaskRequest;
import com.furat.task.domain.entity.Task;

public interface TaskService {
    Task createTask(CreateTaskRequest request);
}
