package com.example.demo.controller;

import com.example.demo.dto.ChangeStatusRequest;
import com.example.demo.dto.DashboardResponse;
import com.example.demo.dto.TaskRequest;
import com.example.demo.dto.TaskResponse;
import com.example.demo.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.example.demo.dto.ChangeEisenhowerRequest;
import com.example.demo.entity.EisenhowerQuadrant;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @GetMapping("/users/tasks/dashboard")
    public DashboardResponse viewDasboard(Authentication authentication){
        String email = authentication.getName();

        return taskService.getDashboard(email);
    }

    @PostMapping("/users/tasks")
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse createTask(
            Authentication authentication,
            @Valid @RequestBody TaskRequest request
    ){
        return taskService.createTask(authentication.getName(), request);
    }

    @GetMapping("/users/tasks")
    public List<TaskResponse> getTasksByUserId(Authentication authentication){

        String email = authentication.getName();

        return taskService.getTasks(email);
    }

    @GetMapping("/tasks/{taskId}")
    public TaskResponse viewTaskDetials(@PathVariable String taskId){
        return taskService.getTaskDetails(taskId);
    }

    @PutMapping("/tasks/{taskId}")
    public TaskResponse updateTask(
            @PathVariable String taskId,
            @Valid @RequestBody TaskRequest request
    ) {
        return taskService.updateTask(taskId, request);
    }

    @PatchMapping("/tasks/{taskId}/status")
    public TaskResponse changeTaskStatus(
            @PathVariable String taskId,
            @Valid @RequestBody ChangeStatusRequest request
    ){
        return taskService.changeTaskStatus(taskId, request);
    }

    @DeleteMapping("/tasks/{taskId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable String taskId){
        taskService.deleteTask(taskId);
    }

    @PatchMapping("/tasks/{taskId}/eisenhower")
    public TaskResponse changeTaskEisenhower(
            @PathVariable String taskId,
            @Valid @RequestBody ChangeEisenhowerRequest request
    ){
        return taskService.changeTaskEisenhower(taskId, request);
    }

    @GetMapping("/users/tasks/eisenhower")
    public List<TaskResponse> getTasksByEisenhowerQuadrant(
            Authentication authentication,
            @RequestParam EisenhowerQuadrant quadrant
    ){
        String email = authentication.getName();

        return  taskService.getTasksByEisenhowerQuadrant(email, quadrant);
    }

    @GetMapping("/users/tasks/eisenhower/analytics")
    public Map<EisenhowerQuadrant, Long> getEisenhowerAnalytics(
            Authentication authentication
    ){
        String email = authentication.getName();

        return taskService.getEisenhowerAnalytics(email);
    }
}
