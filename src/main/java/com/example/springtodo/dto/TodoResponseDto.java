package com.example.springtodo.dto;

import com.example.springtodo.model.Todo;
import com.example.springtodo.model.TodoStatus;

import java.time.LocalDateTime;

/**
 * DTO for Todo response data
 */
public class TodoResponseDto {

  private Long id;
  private String title;
  private String description;
  private TodoStatus status;
  private Integer priority;
  private LocalDateTime dueDate;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
  private LocalDateTime completedAt;
  private boolean overdue;

  // Default constructor
  public TodoResponseDto() {
  }

  // Constructor from Todo entity
  public TodoResponseDto(Todo todo) {
    this.id = todo.getId();
    this.title = todo.getTitle();
    this.description = todo.getDescription();
    this.status = todo.getStatus();
    this.priority = todo.getPriority();
    this.dueDate = todo.getDueDate();
    this.createdAt = todo.getCreatedAt();
    this.updatedAt = todo.getUpdatedAt();
    this.completedAt = todo.getCompletedAt();
    this.overdue = todo.isOverdue();
  }

  // Static factory method
  public static TodoResponseDto from(Todo todo) {
    return new TodoResponseDto(todo);
  }

  // Getters and Setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public TodoStatus getStatus() {
    return status;
  }

  public void setStatus(TodoStatus status) {
    this.status = status;
  }

  public Integer getPriority() {
    return priority;
  }

  public void setPriority(Integer priority) {
    this.priority = priority;
  }

  public LocalDateTime getDueDate() {
    return dueDate;
  }

  public void setDueDate(LocalDateTime dueDate) {
    this.dueDate = dueDate;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public LocalDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }

  public LocalDateTime getCompletedAt() {
    return completedAt;
  }

  public void setCompletedAt(LocalDateTime completedAt) {
    this.completedAt = completedAt;
  }

  public boolean isOverdue() {
    return overdue;
  }

  public void setOverdue(boolean overdue) {
    this.overdue = overdue;
  }

  @Override
  public String toString() {
    return "TodoResponseDto{" +
        "id=" + id +
        ", title='" + title + '\'' +
        ", description='" + description + '\'' +
        ", status=" + status +
        ", priority=" + priority +
        ", dueDate=" + dueDate +
        ", createdAt=" + createdAt +
        ", updatedAt=" + updatedAt +
        ", completedAt=" + completedAt +
        ", overdue=" + overdue +
        '}';
  }
}
