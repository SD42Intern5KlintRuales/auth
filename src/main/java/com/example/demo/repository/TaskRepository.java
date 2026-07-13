package com.example.demo.repository;

import com.example.demo.entity.EisenhowerQuadrant;
import com.example.demo.entity.Task;
import com.example.demo.entity.TaskStatus;
import com.example.demo.entity.TaskPriority;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, String> {
    List<Task> findByUserUserId(String userId);
    long countByUserUserId(String userId);
    long countByUserUserIdAndStatus(String userId, TaskStatus status);
    long countByUserUserIdAndPriority(String userId, TaskPriority priority);
    List<Task> findByUserUserIdOrderByCreatedAtDesc(String userId);

    List<Task> findByUserUserIdAndEisenhowerQuadrant(String userId, EisenhowerQuadrant quadrant);
    long countByUserUserIdAndEisenhowerQuadrant(String userId, EisenhowerQuadrant quadrant);
}
