package com.todo.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
public class TaskResponseDTO {

    private Long id;
    private String title;
    private String description;
    private boolean completed;
    private LocalDateTime deadline;
}