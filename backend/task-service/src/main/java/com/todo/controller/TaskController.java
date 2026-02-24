package com.todo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.todo.service.TaskService;
import com.todo.dto.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public TaskResponseDTO createTask(@RequestBody TaskCreateDTO dto) {
        return taskService.createTask(dto);
    }

    @GetMapping("/user/{userId}")
    public List<TaskResponseDTO> getTasksByUser(@PathVariable Long userId) {
        return taskService.getTasksByUser(userId);
    }

    @PutMapping("/{id}")
    public TaskResponseDTO updateTask(@PathVariable Long id,
                                      @RequestBody TaskUpdateDTO dto) {
        return taskService.updateTask(id, dto);
    }

    @PutMapping("/{id}/complete")
    public TaskResponseDTO markComplete(@PathVariable Long id) {
        return taskService.markTaskComplete(id);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "Task deleted successfully";
    }
}