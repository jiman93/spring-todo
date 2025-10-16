package com.example.springtodo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Todo entity representing a todo item in the system
 */
@Entity
@Table(name = "todos")
public class Todo {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "Title is required")
  @Size(min = 1, max = 255, message = "Title must be between 1 and 255 characters")
  @Column(name = "title", nullable = false)
  private String title;

  @Size(max = 1000, message = "Description must not exceed 1000 characters")
  @Column(name = "description", length = 1000)
  private String description;

  @NotNull(message = "Status is required")
  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false)
  private TodoStatus status;

  @Column(name = "priority")
  private Integer priority; // 1 = High, 2 = Medium, 3 = Low

  @Column(name = "due_date")
  private LocalDateTime dueDate;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at")
  private LocalDateTime updatedAt;

  @Column(name = "completed_at")
  private LocalDateTime completedAt;

  // Default constructor
  public Todo() {
    this.status = TodoStatus.PENDING;
    this.priority = 2; // Default to Medium priority
    this.createdAt = LocalDateTime.now();
    this.updatedAt = LocalDateTime.now();
  }

  // Constructor with required fields
  public Todo(String title, String description) {
    this();
    this.title = title;
    this.description = description;
  }

  // Constructor with all fields
  public Todo(String title, String description, TodoStatus status, Integer priority, LocalDateTime dueDate) {
    this();
    this.title = title;
    this.description = description;
    this.status = status;
    this.priority = priority;
    this.dueDate = dueDate;
  }

  // JPA lifecycle callbacks
  @PrePersist
  protected void onCreate() {
    createdAt = LocalDateTime.now();
    updatedAt = LocalDateTime.now();
  }

  @PreUpdate
  protected void onUpdate() {
    updatedAt = LocalDateTime.now();
    if (status == TodoStatus.COMPLETED && completedAt == null) {
      completedAt = LocalDateTime.now();
    }
  }

  // Business methods
  public boolean isCompleted() {
    return status == TodoStatus.COMPLETED;
  }

  public boolean isOverdue() {
    return dueDate != null && dueDate.isBefore(LocalDateTime.now()) && !isCompleted();
  }

  public void markAsCompleted() {
    this.status = TodoStatus.COMPLETED;
    this.completedAt = LocalDateTime.now();
    this.updatedAt = LocalDateTime.now();
  }

  public void markAsInProgress() {
    this.status = TodoStatus.IN_PROGRESS;
    this.updatedAt = LocalDateTime.now();
  }

  public void cancel() {
    this.status = TodoStatus.CANCELLED;
    this.updatedAt = LocalDateTime.now();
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
    this.updatedAt = LocalDateTime.now();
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

  // equals and hashCode
  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (o == null || getClass() != o.getClass())
      return false;
    Todo todo = (Todo) o;
    return Objects.equals(id, todo.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id);
  }

  @Override
  public String toString() {
    return "Todo{" +
        "id=" + id +
        ", title='" + title + '\'' +
        ", description='" + description + '\'' +
        ", status=" + status +
        ", priority=" + priority +
        ", dueDate=" + dueDate +
        ", createdAt=" + createdAt +
        ", updatedAt=" + updatedAt +
        ", completedAt=" + completedAt +
        '}';
  }
}
