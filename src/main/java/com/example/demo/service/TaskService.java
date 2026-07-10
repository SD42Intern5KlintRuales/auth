package com.example.demo.service;

import com.example.demo.dto.ChangeStatusRequest;
import com.example.demo.dto.DashboardResponse;
import com.example.demo.dto.TaskRequest;
import com.example.demo.dto.TaskResponse;
import com.example.demo.entity.Task;
import com.example.demo.entity.TaskPriority;
import com.example.demo.entity.TaskStatus;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository){
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public DashboardResponse getDashboard(String email){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        String userId = user.getId();

        long totalTasks = taskRepository.countByUserUserId(userId);

        long todoTasks = taskRepository.countByUserUserIdAndStatus(
                userId,
                TaskStatus.TODO
        );

        long inProgressTasks = taskRepository.countByUserUserIdAndStatus(
                userId,
                TaskStatus.IN_PROGRESS
        );

        long doneTasks = taskRepository.countByUserUserIdAndStatus(
                userId,
                TaskStatus.DONE
        );

        long lowPriorityTasks = taskRepository.countByUserUserIdAndPriority(
                userId,
                TaskPriority.LOW
        );

        long mediumPriorityTasks = taskRepository.countByUserUserIdAndPriority(
                userId,
                TaskPriority.MEDIUM
        );

        long highPriorityTasks = taskRepository.countByUserUserIdAndPriority(
                userId,
                TaskPriority.HIGH
        );

        long urgentPriorityTasks = taskRepository.countByUserUserIdAndPriority(
                userId,
                TaskPriority.URGENT
        );

        return new DashboardResponse(
                totalTasks,
                todoTasks,
                inProgressTasks,
                doneTasks,
                lowPriorityTasks,
                mediumPriorityTasks,
                highPriorityTasks,
                urgentPriorityTasks
        );
    }

    public TaskResponse createTask(String email, TaskRequest request){
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

        Task task = new Task(
                request.title(),
                request.description(),
                request.priority(),
                request.dueDate(),
                user
        );

        Task savedTask = taskRepository.save(task);

        return mapToResponse(savedTask);
    }

    public List<TaskResponse> getTasksByUserId(String userId){
        return taskRepository.findByUserUserId(userId).stream().map(this::mapToResponse).toList();
    }

    public TaskResponse getTaskDetails(String taskId){
        Task task = findTaskById(taskId);

        return  mapToResponse(task);
    }

    public List<TaskResponse> getTasks(String email){

        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

        return taskRepository.findByUserUserIdOrderByCreatedAtDesc(user.getId()).stream().map(this::mapToResponse).toList();
    }

    public TaskResponse updateTask(String taskId, TaskRequest request){
        Task task = findTaskById(taskId);

        task.updateTask(
                request.title(),
                request.description(),
                request.priority(),
                request.dueDate()
        );

        Task updatedTask = taskRepository.save(task);

        return mapToResponse(updatedTask);
    }

    public TaskResponse changeTaskStatus(String taskId, ChangeStatusRequest request){
        Task task = findTaskById(taskId);

        task.changeStatus(request.status());

        Task updatedTask = taskRepository.save(task);

        return mapToResponse(updatedTask);
    }

    public void deleteTask(String taskId){
        Task task = findTaskById(taskId);

        taskRepository.delete(task);
    }

    private User findUserById(String userId){
        return userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
    }

    private Task findTaskById(String taskId){
        return taskRepository.findById(taskId).orElseThrow(() -> new RuntimeException("Task not found with ID: " + taskId));
    }

    private TaskResponse mapToResponse(Task task){
        return new TaskResponse(
                task.getTaskId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getDueDate(),
                task.getCreatedAt(),
                task.getUpdatedAt(),
                task.getUser().getId()
        );
    }
}

