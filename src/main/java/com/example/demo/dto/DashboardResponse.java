package com.example.demo.dto;

public record DashboardResponse(
        long totalTasks,
        long todoTasks,
        long inProgressTasks,
        long doneTasks,
        long lowPriorityTasks,
        long mediumPriorityTasks,
        long highPriorityTasks,
        long urgentPriorityTasks
) {
}