package com.todo.service;

import com.todo.dto.*;

import java.util.List;

public interface TaskService {

    TaskResponseDTO createTask(TaskCreateDTO dto);

    List<TaskResponseDTO> getTasksByUser(Long userId);

    TaskResponseDTO updateTask(Long id, TaskUpdateDTO dto);

    TaskResponseDTO markTaskComplete(Long id);

    void deleteTask(Long id);
}