package com.example.demo.dto;

import com.example.demo.entity.EisenhowerQuadrant;
import com.example.demo.entity.TaskPriority;
import com.example.demo.entity.TaskStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TaskResponse(
        String taskId,
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        LocalDate dueDate,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        String userId,
        EisenhowerQuadrant eisenhowerQuadrant,
        Boolean urgent,
        Boolean important
) {
}