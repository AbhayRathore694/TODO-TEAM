package com.todo.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TaskCreateDTO {

    private Long userId;
    private Long collaboratorId;
    private String title;
    private String description;
    private LocalDateTime deadline;
    private String priority;
}