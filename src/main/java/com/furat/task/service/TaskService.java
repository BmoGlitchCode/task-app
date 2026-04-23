package com.furat.task.service;

import com.furat.task.domain.CreateTaskRequest;
import com.furat.task.domain.UpdateTaskRequest;
import com.furat.task.domain.entity.Task;

import java.util.List;

public interface TaskService {
    Task createTask(CreateTaskRequest request);
    Task updateTask(UpdateTaskRequest request);
    List<Task> getTasks();
}
