
package com.intermediate.taskmanagerbackend.controller;

import com.intermediate.taskmanagerbackend.dto.TaskDTO;
import com.intermediate.taskmanagerbackend.dto.TaskResponseDTO;
import com.intermediate.taskmanagerbackend.entity.Task;
import com.intermediate.taskmanagerbackend.mapper.TaskMapper;
import com.intermediate.taskmanagerbackend.service.TaskService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:5173")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskResponseDTO> createTask(@RequestBody TaskDTO dto, Authentication authentication){
        Jwt jwt = (Jwt) authentication.getPrincipal();
        Task task = taskService.createTask(dto.getTitle(), dto.getDescription(), jwt.getSubject(), jwt.getClaim("email"));
        return ResponseEntity.ok(TaskMapper.toResponse(task));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> getTask(@PathVariable Long id, Authentication authentication){
        Jwt jwt = (Jwt) authentication.getPrincipal();
        Task task = taskService.getTaskById(id, jwt.getSubject());
        return ResponseEntity.ok(TaskMapper.toResponse(task));
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks(Authentication authentication){
        Jwt jwt = (Jwt) authentication.getPrincipal();
        List<Task> tasks = taskService.getAllTasksByUser(jwt.getSubject());
        List<TaskResponseDTO> dtoList = tasks.stream().map(TaskMapper::toResponse).collect(Collectors.toList());
        return ResponseEntity.ok(dtoList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(@PathVariable Long id, @RequestBody TaskDTO dto, Authentication authentication){
        Jwt jwt = (Jwt) authentication.getPrincipal();
        Task task = taskService.updateTask(id, dto, jwt.getSubject());
        return ResponseEntity.ok(TaskMapper.toResponse(task));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id, Authentication authentication){
        Jwt jwt = (Jwt) authentication.getPrincipal();
        taskService.deleteTask(id, jwt.getSubject());
        return ResponseEntity.noContent().build();
    }
}
