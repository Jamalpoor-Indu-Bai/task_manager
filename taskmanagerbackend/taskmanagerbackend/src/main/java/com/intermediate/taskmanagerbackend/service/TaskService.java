
package com.intermediate.taskmanagerbackend.service;

import com.intermediate.taskmanagerbackend.dto.TaskDTO;
import com.intermediate.taskmanagerbackend.entity.Task;
import com.intermediate.taskmanagerbackend.entity.TaskPriority;
import com.intermediate.taskmanagerbackend.entity.TaskStatus;
import com.intermediate.taskmanagerbackend.entity.User;
import com.intermediate.taskmanagerbackend.exception.ResourceNotFoundException;
import com.intermediate.taskmanagerbackend.repository.TaskRepository;
import com.intermediate.taskmanagerbackend.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public Task createTask(String title, String description, String keycloakUserId, String email){
        User user = userRepository.findByKeycloakUserId(keycloakUserId)
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setKeycloakUserId(keycloakUserId);
                    newUser.setEmail(email);
                    newUser.setActive(true);
                    return userRepository.save(newUser);
                });

        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setStatus(TaskStatus.PENDING);
        task.setPriority(TaskPriority.MEDIUM);
        task.setUser(user);
        return taskRepository.save(task);
    }

    public Task getTaskById(Long id, String keycloakUserId){
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        if(!task.getUser().getKeycloakUserId().equals(keycloakUserId))
            throw new ResourceNotFoundException("Task not found");
        return task;
    }

    public List<Task> getAllTasksByUser(String keycloakUserId){
        User user = userRepository.findByKeycloakUserId(keycloakUserId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return taskRepository.findByUser(user);
    }

    public Task updateTask(Long id, TaskDTO dto, String keycloakUserId){
        Task task = getTaskById(id, keycloakUserId);
        if(dto.getTitle() != null) task.setTitle(dto.getTitle());
        if(dto.getDescription() != null) task.setDescription(dto.getDescription());
        if(dto.getStatus() != null) task.setStatus(dto.getStatus());
        if(dto.getPriority() != null) task.setPriority(dto.getPriority());
        return taskRepository.save(task);
    }

    public void deleteTask(Long id, String keycloakUserId){
        Task task = getTaskById(id, keycloakUserId);
        taskRepository.delete(task);
    }
}
