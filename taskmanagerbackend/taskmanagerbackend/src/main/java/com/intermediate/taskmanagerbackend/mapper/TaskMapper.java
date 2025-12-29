package com.intermediate.taskmanagerbackend.mapper;

import com.intermediate.taskmanagerbackend.dto.TaskDTO;
import com.intermediate.taskmanagerbackend.dto.TaskResponseDTO;
import com.intermediate.taskmanagerbackend.entity.Task;
import com.intermediate.taskmanagerbackend.entity.User;

public class TaskMapper {

    public static TaskDTO toTaskDTO(Task task){
        if(task==null) return null;
        TaskDTO taskDTO=new TaskDTO();
        taskDTO.setId(task.getId());
        taskDTO.setTitle(task.getTitle());
        taskDTO.setDescription(task.getDescription());
        taskDTO.setStatus(task.getStatus());
        taskDTO.setPriority(task.getPriority());
        taskDTO.setCreatedAt(task.getCreatedAt());
        taskDTO.setUpdatedAt(task.getUpdatedAt());
        taskDTO.setId(task.getUser().getId());
        return taskDTO;
    }

    public static Task toTaskEntity(TaskDTO taskDTO, User user){
        if(taskDTO==null) return null;
        Task task=new Task();
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setStatus(taskDTO.getStatus());
        task.setPriority(taskDTO.getPriority());
        task.setUser(user);
        return task;

    }

    public static TaskResponseDTO toResponse(Task task){
        TaskResponseDTO dto = new TaskResponseDTO();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());
        dto.setPriority(task.getPriority());
        dto.setCreatedAt(task.getCreatedAt());
        dto.setUpdatedAt(task.getUpdatedAt());
        return dto;
    }
}
