package com.example.springtodo.dto;

import java.time.LocalDateTime;

/**
 * Generic API response wrapper
 */
public class ApiResponse<T> {

  private boolean success;
  private String message;
  private T data;
  private LocalDateTime timestamp;
  private int status;

  // Default constructor
  public ApiResponse() {
    this.timestamp = LocalDateTime.now();
  }

  // Constructor with success and message
  public ApiResponse(boolean success, String message) {
    this();
    this.success = success;
    this.message = message;
  }

  // Constructor with success, message, and data
  public ApiResponse(boolean success, String message, T data) {
    this(success, message);
    this.data = data;
  }

  // Constructor with success, message, data, and status
  public ApiResponse(boolean success, String message, T data, int status) {
    this(success, message, data);
    this.status = status;
  }

  // Static factory methods for success responses
  public static <T> ApiResponse<T> success(String message, T data) {
    return new ApiResponse<>(true, message, data, 200);
  }

  public static <T> ApiResponse<T> success(String message) {
    return new ApiResponse<>(true, message, null, 200);
  }

  public static <T> ApiResponse<T> success(T data) {
    return new ApiResponse<>(true, "Operation successful", data, 200);
  }

  // Static factory methods for error responses
  public static <T> ApiResponse<T> error(String message, int status) {
    return new ApiResponse<>(false, message, null, status);
  }

  public static <T> ApiResponse<T> error(String message) {
    return new ApiResponse<>(false, message, null, 400);
  }

  public static <T> ApiResponse<T> notFound(String message) {
    return new ApiResponse<>(false, message, null, 404);
  }

  public static <T> ApiResponse<T> badRequest(String message) {
    return new ApiResponse<>(false, message, null, 400);
  }

  public static <T> ApiResponse<T> internalError(String message) {
    return new ApiResponse<>(false, message, null, 500);
  }

  // Getters and Setters
  public boolean isSuccess() {
    return success;
  }

  public void setSuccess(boolean success) {
    this.success = success;
  }

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public T getData() {
    return data;
  }

  public void setData(T data) {
    this.data = data;
  }

  public LocalDateTime getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(LocalDateTime timestamp) {
    this.timestamp = timestamp;
  }

  public int getStatus() {
    return status;
  }

  public void setStatus(int status) {
    this.status = status;
  }

  @Override
  public String toString() {
    return "ApiResponse{" +
        "success=" + success +
        ", message='" + message + '\'' +
        ", data=" + data +
        ", timestamp=" + timestamp +
        ", status=" + status +
        '}';
  }
}
