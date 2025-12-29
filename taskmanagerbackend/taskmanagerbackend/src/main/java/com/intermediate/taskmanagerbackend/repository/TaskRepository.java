package com.intermediate.taskmanagerbackend.repository;

import com.intermediate.taskmanagerbackend.entity.Task;
import com.intermediate.taskmanagerbackend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task,Long> {
    List<Task> findByUser(User user);
}
