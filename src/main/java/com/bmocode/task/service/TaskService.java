package com.bmocode.task.service;

import com.bmocode.task.domain.CreateTaskRequest;
import com.bmocode.task.domain.UpdateTaskRequest;
import com.bmocode.task.domain.entity.Task;

import java.util.List;
import java.util.UUID;

public interface TaskService {
    Task createTask(CreateTaskRequest request);
    Task updateTask(UpdateTaskRequest request);
    List<Task> getTasks();
    void deleteTask(UUID taskId);
}
