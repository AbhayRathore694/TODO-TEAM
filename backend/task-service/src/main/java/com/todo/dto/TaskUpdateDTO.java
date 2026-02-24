package com.todo.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TaskUpdateDTO {

    private String title;
    private String description;
    private LocalDateTime deadline;
    private String priority;
}