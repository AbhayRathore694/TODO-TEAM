package com.todo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.todo.entity.*;
import com.todo.repository.TaskRepository;
import com.todo.dto.*;
import com.todo.exception.ResourceNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public TaskResponseDTO createTask(TaskCreateDTO dto) {

        Task task = Task.builder()
                .userId(dto.getUserId())
                .collaboratorId(dto.getCollaboratorId())
                .title(dto.getTitle())
                .description(dto.getDescription())
                .deadline(dto.getDeadline())
                .priority(Priority.valueOf(dto.getPriority()))
                .build();

        taskRepository.save(task);

        return mapToDTO(task);
    }

    @Override
    public List<TaskResponseDTO> getTasksByUser(Long userId) {

        return taskRepository.findByUserId(userId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TaskResponseDTO updateTask(Long id, TaskUpdateDTO dto) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setDeadline(dto.getDeadline());
        task.setPriority(Priority.valueOf(dto.getPriority()));

        return mapToDTO(task);
    }

    @Override
    public TaskResponseDTO markTaskComplete(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));

        task.setStatus(Status.COMPLETED);

        return mapToDTO(task);
    }

    @Override
    public void deleteTask(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));

        taskRepository.delete(task);
    }

    private TaskResponseDTO mapToDTO(Task task) {

        return TaskResponseDTO.builder()
                .id(task.getId())
                .userId(task.getUserId())
                .collaboratorId(task.getCollaboratorId())
                .title(task.getTitle())
                .description(task.getDescription())
                .deadline(task.getDeadline())
                .status(task.getStatus().name())
                .priority(task.getPriority().name())
                .build();
    }
}