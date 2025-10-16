package com.example.springtodo.model;

/**
 * Enum representing the status of a Todo item
 */
public enum TodoStatus {
  PENDING("Pending"),
  IN_PROGRESS("In Progress"),
  COMPLETED("Completed"),
  CANCELLED("Cancelled");

  private final String displayName;

  TodoStatus(String displayName) {
    this.displayName = displayName;
  }

  public String getDisplayName() {
    return displayName;
  }

  @Override
  public String toString() {
    return displayName;
  }
}
