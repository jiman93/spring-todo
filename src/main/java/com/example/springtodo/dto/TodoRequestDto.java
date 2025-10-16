package com.example.springtodo.dto;

import com.example.springtodo.model.TodoStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

import java.time.LocalDateTime;

/**
 * DTO for Todo creation and update requests
 */
public class TodoRequestDto {

  @NotBlank(message = "Title is required")
  @Size(min = 1, max = 255, message = "Title must be between 1 and 255 characters")
  private String title;

  @Size(max = 1000, message = "Description must not exceed 1000 characters")
  private String description;

  @NotNull(message = "Status is required")
  private TodoStatus status;

  @Min(value = 1, message = "Priority must be between 1 and 3")
  @Max(value = 3, message = "Priority must be between 1 and 3")
  private Integer priority;

  private LocalDateTime dueDate;

  // Default constructor
  public TodoRequestDto() {
  }

  // Constructor with all fields
  public TodoRequestDto(String title, String description, TodoStatus status, Integer priority, LocalDateTime dueDate) {
    this.title = title;
    this.description = description;
    this.status = status;
    this.priority = priority;
    this.dueDate = dueDate;
  }

  // Getters and Setters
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

  @Override
  public String toString() {
    return "TodoRequestDto{" +
        "title='" + title + '\'' +
        ", description='" + description + '\'' +
        ", status=" + status +
        ", priority=" + priority +
        ", dueDate=" + dueDate +
        '}';
  }
}
