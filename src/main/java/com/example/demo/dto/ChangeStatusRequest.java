package com.example.demo.dto;

import com.example.demo.entity.TaskStatus;
import jakarta.validation.constraints.NotNull;

public record ChangeStatusRequest(
        @NotNull(message = "Status is required")
        TaskStatus status
) {
}