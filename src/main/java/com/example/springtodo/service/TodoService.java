package com.example.springtodo.service;

import com.example.springtodo.model.Todo;
import com.example.springtodo.model.TodoStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for Todo business operations
 */
public interface TodoService {

  // Basic CRUD operations
  Todo createTodo(Todo todo);

  Optional<Todo> getTodoById(Long id);

  List<Todo> getAllTodos();

  Todo updateTodo(Long id, Todo todo);

  void deleteTodo(Long id);

  boolean existsById(Long id);

  // Pagination support
  Page<Todo> getAllTodos(Pageable pageable);

  // Status-based operations
  List<Todo> getTodosByStatus(TodoStatus status);

  Page<Todo> getTodosByStatus(TodoStatus status, Pageable pageable);

  Todo updateTodoStatus(Long id, TodoStatus status);

  Todo markAsCompleted(Long id);

  Todo markAsInProgress(Long id);

  Todo cancelTodo(Long id);

  // Priority-based operations
  List<Todo> getTodosByPriority(Integer priority);

  List<Todo> getHighPriorityTodos();

  Todo updateTodoPriority(Long id, Integer priority);

  // Search operations
  List<Todo> searchTodosByTitle(String title);

  List<Todo> searchTodosByDescription(String description);

  List<Todo> searchTodosByKeyword(String keyword);

  Page<Todo> searchTodosByKeyword(String keyword, Pageable pageable);

  // Date-based operations
  List<Todo> getOverdueTodos();

  List<Todo> getTodosDueToday();

  List<Todo> getTodosDueInRange(LocalDateTime startDate, LocalDateTime endDate);

  List<Todo> getRecentlyCompletedTodos(int days);

  // Advanced filtering
  List<Todo> getTodosByMultipleCriteria(TodoStatus status, Integer priority, String keyword);

  Page<Todo> getTodosByMultipleCriteria(TodoStatus status, Integer priority, String keyword, Pageable pageable);

  // Statistics
  long getTotalTodoCount();

  long getTodoCountByStatus(TodoStatus status);

  long getTodoCountByPriority(Integer priority);

  long getOverdueTodoCount();

  // Bulk operations
  List<Todo> markMultipleAsCompleted(List<Long> ids);

  List<Todo> markMultipleAsInProgress(List<Long> ids);

  List<Todo> cancelMultipleTodos(List<Long> ids);

  void deleteMultipleTodos(List<Long> ids);

  // Validation and business rules
  boolean isTodoOverdue(Long id);

  boolean canUpdateTodo(Long id);

  boolean canDeleteTodo(Long id);

  // Utility methods
  List<Todo> getTodosWithoutDueDate();

  List<Todo> getTodosWithDueDate();

  Optional<Todo> getTodoByTitle(String title);

  boolean isTitleUnique(String title);

  boolean isTitleUniqueExcludingId(String title, Long id);
}
