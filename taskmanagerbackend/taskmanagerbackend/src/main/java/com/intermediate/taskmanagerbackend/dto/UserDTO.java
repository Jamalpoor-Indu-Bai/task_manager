package com.intermediate.taskmanagerbackend.dto;

import com.intermediate.taskmanagerbackend.entity.Role;
import com.intermediate.taskmanagerbackend.entity.Task;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
    private Long id;
    private String name;
    private String email;
    private Role role;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


//    private List<Task> taskList;
}
