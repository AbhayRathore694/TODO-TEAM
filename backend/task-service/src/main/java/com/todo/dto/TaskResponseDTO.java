package com.todo.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class TaskResponseDTO {

    private Long id;
    private Long userId;
    private Long collaboratorId;
    private String title;
    private String description;
    private LocalDateTime deadline;
    private String status;
    private String priority;
}