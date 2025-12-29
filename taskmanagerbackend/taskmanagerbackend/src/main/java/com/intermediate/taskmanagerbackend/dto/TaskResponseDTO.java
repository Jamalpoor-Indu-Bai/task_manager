package com.intermediate.taskmanagerbackend.dto;

import com.intermediate.taskmanagerbackend.entity.TaskPriority;
import com.intermediate.taskmanagerbackend.entity.TaskStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TaskResponseDTO {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

