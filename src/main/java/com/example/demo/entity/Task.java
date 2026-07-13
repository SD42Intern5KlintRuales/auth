package com.example.demo.entity;

import com.sun.source.util.TaskListener;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @Column(name = "task_id")
    private String taskId;

    private String title;
    private String description;

    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    @Enumerated(EnumType.STRING)
    private TaskPriority priority;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private LocalDate dueDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    private EisenhowerQuadrant eisenhowerQuadrant;

    private Boolean urgent;
    private Boolean important;

    public Task(){

    }

    public Task(String title, String description, TaskPriority priority, LocalDate dueDate, User user){
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = TaskStatus.TODO;
        this.dueDate = dueDate;
        this.user = user;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PrePersist
    public void generateTaskId(){
        if(this.taskId == null){
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
            this.taskId = "TASK-" + timestamp;
        }

        if(this.createdAt == null){
            this.createdAt = LocalDateTime.now();
        }

        this.updatedAt = LocalDateTime.now();

        if(this.status == null){
            this.status = TaskStatus.TODO;
        }
    }

    @PreUpdate
    public void updatetimeStamp(){
        this.updatedAt = LocalDateTime.now();
    }

    public void updateTask(String title, String description, TaskPriority priority, LocalDate dueDate){
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.updatedAt = LocalDateTime.now();
    }

    public void changeStatus(TaskStatus status){
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }

    public void updateEisenhower(EisenhowerQuadrant quadrant, Boolean urgent, Boolean important) {
        this.eisenhowerQuadrant = quadrant;
        this.urgent = urgent;
        this.important = important;
    }

    public String getTaskId() {
        return taskId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public EisenhowerQuadrant getEisenhowerQuadrant() {
        return eisenhowerQuadrant;
    }

    public Boolean getUrgent() {
        return urgent;
    }

    public Boolean getImportant() {
        return important;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public User getUser(){
        return user;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public void setPriority(TaskPriority priority) {
        this.priority = priority;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public void setEisenhowerQuadrant(EisenhowerQuadrant eisenhowerQuadrant) {
        this.eisenhowerQuadrant = eisenhowerQuadrant;
    }

    public void setUrgent(Boolean urgent) {
        this.urgent = urgent;
    }

    public void setImportant(Boolean important) {
        this.important = important;
    }
}
