package com.example.springtodo.service;

import com.example.springtodo.model.Todo;
import com.example.springtodo.model.TodoStatus;
import com.example.springtodo.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for Todo business operations
 */
@Service
@Transactional
public class TodoServiceImpl implements TodoService {

  private final TodoRepository todoRepository;

  @Autowired
  public TodoServiceImpl(TodoRepository todoRepository) {
    this.todoRepository = todoRepository;
  }

  // Basic CRUD operations
  @Override
  public Todo createTodo(Todo todo) {
    if (todo.getTitle() == null || todo.getTitle().trim().isEmpty()) {
      throw new IllegalArgumentException("Todo title cannot be null or empty");
    }

    // Check if title already exists
    if (!isTitleUnique(todo.getTitle())) {
      throw new IllegalArgumentException("Todo with title '" + todo.getTitle() + "' already exists");
    }

    // Set default values if not provided
    if (todo.getStatus() == null) {
      todo.setStatus(TodoStatus.PENDING);
    }
    if (todo.getPriority() == null) {
      todo.setPriority(2); // Default to Medium priority
    }

    return todoRepository.save(todo);
  }

  @Override
  @Transactional(readOnly = true)
  public Optional<Todo> getTodoById(Long id) {
    return todoRepository.findById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Todo> getAllTodos() {
    return todoRepository.findAll();
  }

  @Override
  public Todo updateTodo(Long id, Todo todo) {
    Todo existingTodo = todoRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Todo with id " + id + " not found"));

    // Check if title is unique (excluding current todo)
    if (!isTitleUniqueExcludingId(todo.getTitle(), id)) {
      throw new IllegalArgumentException("Todo with title '" + todo.getTitle() + "' already exists");
    }

    // Update fields
    existingTodo.setTitle(todo.getTitle());
    existingTodo.setDescription(todo.getDescription());
    existingTodo.setStatus(todo.getStatus());
    existingTodo.setPriority(todo.getPriority());
    existingTodo.setDueDate(todo.getDueDate());

    return todoRepository.save(existingTodo);
  }

  @Override
  public void deleteTodo(Long id) {
    if (!todoRepository.existsById(id)) {
      throw new IllegalArgumentException("Todo with id " + id + " not found");
    }
    todoRepository.deleteById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public boolean existsById(Long id) {
    return todoRepository.existsById(id);
  }

  // Pagination support
  @Override
  @Transactional(readOnly = true)
  public Page<Todo> getAllTodos(Pageable pageable) {
    return todoRepository.findAll(pageable);
  }

  // Status-based operations
  @Override
  @Transactional(readOnly = true)
  public List<Todo> getTodosByStatus(TodoStatus status) {
    return todoRepository.findByStatus(status);
  }

  @Override
  @Transactional(readOnly = true)
  public Page<Todo> getTodosByStatus(TodoStatus status, Pageable pageable) {
    return todoRepository.findByStatus(status, pageable);
  }

  @Override
  public Todo updateTodoStatus(Long id, TodoStatus status) {
    Todo todo = todoRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Todo with id " + id + " not found"));

    todo.setStatus(status);
    return todoRepository.save(todo);
  }

  @Override
  public Todo markAsCompleted(Long id) {
    Todo todo = todoRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Todo with id " + id + " not found"));

    todo.markAsCompleted();
    return todoRepository.save(todo);
  }

  @Override
  public Todo markAsInProgress(Long id) {
    Todo todo = todoRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Todo with id " + id + " not found"));

    todo.markAsInProgress();
    return todoRepository.save(todo);
  }

  @Override
  public Todo cancelTodo(Long id) {
    Todo todo = todoRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Todo with id " + id + " not found"));

    todo.cancel();
    return todoRepository.save(todo);
  }

  // Priority-based operations
  @Override
  @Transactional(readOnly = true)
  public List<Todo> getTodosByPriority(Integer priority) {
    return todoRepository.findByPriority(priority);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Todo> getHighPriorityTodos() {
    return todoRepository.findHighPriorityTodos();
  }

  @Override
  public Todo updateTodoPriority(Long id, Integer priority) {
    Todo todo = todoRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Todo with id " + id + " not found"));

    todo.setPriority(priority);
    return todoRepository.save(todo);
  }

  // Search operations
  @Override
  @Transactional(readOnly = true)
  public List<Todo> searchTodosByTitle(String title) {
    return todoRepository.findByTitleContainingIgnoreCase(title);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Todo> searchTodosByDescription(String description) {
    return todoRepository.findByDescriptionContainingIgnoreCase(description);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Todo> searchTodosByKeyword(String keyword) {
    return todoRepository.findByTitleOrDescriptionContainingIgnoreCase(keyword);
  }

  @Override
  @Transactional(readOnly = true)
  public Page<Todo> searchTodosByKeyword(String keyword, Pageable pageable) {
    return todoRepository.findByTitleOrDescriptionContainingIgnoreCase(keyword, pageable);
  }

  // Date-based operations
  @Override
  @Transactional(readOnly = true)
  public List<Todo> getOverdueTodos() {
    return todoRepository.findOverdueTodos(LocalDateTime.now());
  }

  @Override
  @Transactional(readOnly = true)
  public List<Todo> getTodosDueToday() {
    return todoRepository.findTodosDueToday(LocalDateTime.now());
  }

  @Override
  @Transactional(readOnly = true)
  public List<Todo> getTodosDueInRange(LocalDateTime startDate, LocalDateTime endDate) {
    return todoRepository.findTodosByDueDateRange(startDate, endDate);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Todo> getRecentlyCompletedTodos(int days) {
    LocalDateTime since = LocalDateTime.now().minusDays(days);
    return todoRepository.findRecentlyCompletedTodos(since);
  }

  // Advanced filtering
  @Override
  @Transactional(readOnly = true)
  public List<Todo> getTodosByMultipleCriteria(TodoStatus status, Integer priority, String keyword) {
    return todoRepository.findByMultipleCriteria(status, priority, keyword);
  }

  @Override
  @Transactional(readOnly = true)
  public Page<Todo> getTodosByMultipleCriteria(TodoStatus status, Integer priority, String keyword, Pageable pageable) {
    return todoRepository.findByMultipleCriteria(status, priority, keyword, pageable);
  }

  // Statistics
  @Override
  @Transactional(readOnly = true)
  public long getTotalTodoCount() {
    return todoRepository.count();
  }

  @Override
  @Transactional(readOnly = true)
  public long getTodoCountByStatus(TodoStatus status) {
    return todoRepository.countByStatus(status);
  }

  @Override
  @Transactional(readOnly = true)
  public long getTodoCountByPriority(Integer priority) {
    return todoRepository.countByPriority(priority);
  }

  @Override
  @Transactional(readOnly = true)
  public long getOverdueTodoCount() {
    return todoRepository.countOverdueTodos(LocalDateTime.now());
  }

  // Bulk operations
  @Override
  public List<Todo> markMultipleAsCompleted(List<Long> ids) {
    List<Todo> todos = todoRepository.findAllById(ids);
    todos.forEach(Todo::markAsCompleted);
    return todoRepository.saveAll(todos);
  }

  @Override
  public List<Todo> markMultipleAsInProgress(List<Long> ids) {
    List<Todo> todos = todoRepository.findAllById(ids);
    todos.forEach(Todo::markAsInProgress);
    return todoRepository.saveAll(todos);
  }

  @Override
  public List<Todo> cancelMultipleTodos(List<Long> ids) {
    List<Todo> todos = todoRepository.findAllById(ids);
    todos.forEach(Todo::cancel);
    return todoRepository.saveAll(todos);
  }

  @Override
  public void deleteMultipleTodos(List<Long> ids) {
    todoRepository.deleteAllById(ids);
  }

  // Validation and business rules
  @Override
  @Transactional(readOnly = true)
  public boolean isTodoOverdue(Long id) {
    return todoRepository.findById(id)
        .map(Todo::isOverdue)
        .orElse(false);
  }

  @Override
  @Transactional(readOnly = true)
  public boolean canUpdateTodo(Long id) {
    return todoRepository.existsById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public boolean canDeleteTodo(Long id) {
    return todoRepository.existsById(id);
  }

  // Utility methods
  @Override
  @Transactional(readOnly = true)
  public List<Todo> getTodosWithoutDueDate() {
    return todoRepository.findByDueDateIsNull();
  }

  @Override
  @Transactional(readOnly = true)
  public List<Todo> getTodosWithDueDate() {
    return todoRepository.findByDueDateIsNotNull();
  }

  @Override
  @Transactional(readOnly = true)
  public Optional<Todo> getTodoByTitle(String title) {
    return todoRepository.findByTitleIgnoreCase(title);
  }

  @Override
  @Transactional(readOnly = true)
  public boolean isTitleUnique(String title) {
    return !todoRepository.existsByTitleIgnoreCase(title);
  }

  @Override
  @Transactional(readOnly = true)
  public boolean isTitleUniqueExcludingId(String title, Long id) {
    Optional<Todo> existingTodo = todoRepository.findByTitleIgnoreCase(title);
    return existingTodo.isEmpty() || existingTodo.get().getId().equals(id);
  }
}
