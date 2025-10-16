package com.example.springtodo.controller;

import com.example.springtodo.dto.ApiResponse;
import com.example.springtodo.dto.TodoRequestDto;
import com.example.springtodo.dto.TodoResponseDto;
import com.example.springtodo.model.Todo;
import com.example.springtodo.model.TodoStatus;
import com.example.springtodo.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Todo operations
 */
@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "*")
public class TodoController {

  private final TodoService todoService;

  @Autowired
  public TodoController(TodoService todoService) {
    this.todoService = todoService;
  }

  // Create a new todo
  @PostMapping
  public ResponseEntity<ApiResponse<TodoResponseDto>> createTodo(@Valid @RequestBody TodoRequestDto todoRequest) {
    try {
      Todo todo = new Todo();
      todo.setTitle(todoRequest.getTitle());
      todo.setDescription(todoRequest.getDescription());
      todo.setStatus(todoRequest.getStatus());
      todo.setPriority(todoRequest.getPriority());
      todo.setDueDate(todoRequest.getDueDate());

      Todo createdTodo = todoService.createTodo(todo);
      TodoResponseDto responseDto = TodoResponseDto.from(createdTodo);

      return ResponseEntity.status(HttpStatus.CREATED)
          .body(ApiResponse.success("Todo created successfully", responseDto));
    } catch (IllegalArgumentException e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error(e.getMessage()));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to create todo: " + e.getMessage()));
    }
  }

  // Get all todos with pagination
  @GetMapping
  public ResponseEntity<ApiResponse<Page<TodoResponseDto>>> getAllTodos(
      @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
    try {
      Page<Todo> todos = todoService.getAllTodos(pageable);
      Page<TodoResponseDto> responseDtos = todos.map(TodoResponseDto::from);

      return ResponseEntity.ok(ApiResponse.success("Todos retrieved successfully", responseDtos));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to retrieve todos: " + e.getMessage()));
    }
  }

  // Get all todos without pagination
  @GetMapping("/all")
  public ResponseEntity<ApiResponse<List<TodoResponseDto>>> getAllTodosList() {
    try {
      List<Todo> todos = todoService.getAllTodos();
      List<TodoResponseDto> responseDtos = todos.stream()
          .map(TodoResponseDto::from)
          .collect(Collectors.toList());

      return ResponseEntity.ok(ApiResponse.success("Todos retrieved successfully", responseDtos));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to retrieve todos: " + e.getMessage()));
    }
  }

  // Get todo by ID
  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<TodoResponseDto>> getTodoById(@PathVariable Long id) {
    try {
      return todoService.getTodoById(id)
          .map(
              todo -> ResponseEntity.ok(ApiResponse.success("Todo retrieved successfully", TodoResponseDto.from(todo))))
          .orElse(ResponseEntity.notFound().build());
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to retrieve todo: " + e.getMessage()));
    }
  }

  // Update todo
  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<TodoResponseDto>> updateTodo(@PathVariable Long id,
      @Valid @RequestBody TodoRequestDto todoRequest) {
    try {
      Todo todo = new Todo();
      todo.setTitle(todoRequest.getTitle());
      todo.setDescription(todoRequest.getDescription());
      todo.setStatus(todoRequest.getStatus());
      todo.setPriority(todoRequest.getPriority());
      todo.setDueDate(todoRequest.getDueDate());

      Todo updatedTodo = todoService.updateTodo(id, todo);
      TodoResponseDto responseDto = TodoResponseDto.from(updatedTodo);

      return ResponseEntity.ok(ApiResponse.success("Todo updated successfully", responseDto));
    } catch (IllegalArgumentException e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error(e.getMessage()));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to update todo: " + e.getMessage()));
    }
  }

  // Delete todo
  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Void>> deleteTodo(@PathVariable Long id) {
    try {
      todoService.deleteTodo(id);
      return ResponseEntity.ok(ApiResponse.success("Todo deleted successfully"));
    } catch (IllegalArgumentException e) {
      return ResponseEntity.notFound().build();
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to delete todo: " + e.getMessage()));
    }
  }

  // Get todos by status
  @GetMapping("/status/{status}")
  public ResponseEntity<ApiResponse<List<TodoResponseDto>>> getTodosByStatus(@PathVariable TodoStatus status) {
    try {
      List<Todo> todos = todoService.getTodosByStatus(status);
      List<TodoResponseDto> responseDtos = todos.stream()
          .map(TodoResponseDto::from)
          .collect(Collectors.toList());

      return ResponseEntity.ok(ApiResponse.success("Todos retrieved successfully", responseDtos));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to retrieve todos: " + e.getMessage()));
    }
  }

  // Get todos by status with pagination
  @GetMapping("/status/{status}/page")
  public ResponseEntity<ApiResponse<Page<TodoResponseDto>>> getTodosByStatusWithPagination(
      @PathVariable TodoStatus status,
      @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
    try {
      Page<Todo> todos = todoService.getTodosByStatus(status, pageable);
      Page<TodoResponseDto> responseDtos = todos.map(TodoResponseDto::from);

      return ResponseEntity.ok(ApiResponse.success("Todos retrieved successfully", responseDtos));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to retrieve todos: " + e.getMessage()));
    }
  }

  // Update todo status
  @PatchMapping("/{id}/status")
  public ResponseEntity<ApiResponse<TodoResponseDto>> updateTodoStatus(@PathVariable Long id,
      @RequestParam TodoStatus status) {
    try {
      Todo updatedTodo = todoService.updateTodoStatus(id, status);
      TodoResponseDto responseDto = TodoResponseDto.from(updatedTodo);

      return ResponseEntity.ok(ApiResponse.success("Todo status updated successfully", responseDto));
    } catch (IllegalArgumentException e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error(e.getMessage()));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to update todo status: " + e.getMessage()));
    }
  }

  // Mark todo as completed
  @PatchMapping("/{id}/complete")
  public ResponseEntity<ApiResponse<TodoResponseDto>> markAsCompleted(@PathVariable Long id) {
    try {
      Todo completedTodo = todoService.markAsCompleted(id);
      TodoResponseDto responseDto = TodoResponseDto.from(completedTodo);

      return ResponseEntity.ok(ApiResponse.success("Todo marked as completed", responseDto));
    } catch (IllegalArgumentException e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error(e.getMessage()));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to mark todo as completed: " + e.getMessage()));
    }
  }

  // Mark todo as in progress
  @PatchMapping("/{id}/in-progress")
  public ResponseEntity<ApiResponse<TodoResponseDto>> markAsInProgress(@PathVariable Long id) {
    try {
      Todo inProgressTodo = todoService.markAsInProgress(id);
      TodoResponseDto responseDto = TodoResponseDto.from(inProgressTodo);

      return ResponseEntity.ok(ApiResponse.success("Todo marked as in progress", responseDto));
    } catch (IllegalArgumentException e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error(e.getMessage()));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to mark todo as in progress: " + e.getMessage()));
    }
  }

  // Cancel todo
  @PatchMapping("/{id}/cancel")
  public ResponseEntity<ApiResponse<TodoResponseDto>> cancelTodo(@PathVariable Long id) {
    try {
      Todo cancelledTodo = todoService.cancelTodo(id);
      TodoResponseDto responseDto = TodoResponseDto.from(cancelledTodo);

      return ResponseEntity.ok(ApiResponse.success("Todo cancelled", responseDto));
    } catch (IllegalArgumentException e) {
      return ResponseEntity.badRequest()
          .body(ApiResponse.error(e.getMessage()));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to cancel todo: " + e.getMessage()));
    }
  }

  // Search todos by keyword
  @GetMapping("/search")
  public ResponseEntity<ApiResponse<List<TodoResponseDto>>> searchTodos(@RequestParam String keyword) {
    try {
      List<Todo> todos = todoService.searchTodosByKeyword(keyword);
      List<TodoResponseDto> responseDtos = todos.stream()
          .map(TodoResponseDto::from)
          .collect(Collectors.toList());

      return ResponseEntity.ok(ApiResponse.success("Search completed successfully", responseDtos));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to search todos: " + e.getMessage()));
    }
  }

  // Search todos by keyword with pagination
  @GetMapping("/search/page")
  public ResponseEntity<ApiResponse<Page<TodoResponseDto>>> searchTodosWithPagination(
      @RequestParam String keyword,
      @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
    try {
      Page<Todo> todos = todoService.searchTodosByKeyword(keyword, pageable);
      Page<TodoResponseDto> responseDtos = todos.map(TodoResponseDto::from);

      return ResponseEntity.ok(ApiResponse.success("Search completed successfully", responseDtos));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to search todos: " + e.getMessage()));
    }
  }

  // Get overdue todos
  @GetMapping("/overdue")
  public ResponseEntity<ApiResponse<List<TodoResponseDto>>> getOverdueTodos() {
    try {
      List<Todo> todos = todoService.getOverdueTodos();
      List<TodoResponseDto> responseDtos = todos.stream()
          .map(TodoResponseDto::from)
          .collect(Collectors.toList());

      return ResponseEntity.ok(ApiResponse.success("Overdue todos retrieved successfully", responseDtos));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to retrieve overdue todos: " + e.getMessage()));
    }
  }

  // Get todos due today
  @GetMapping("/due-today")
  public ResponseEntity<ApiResponse<List<TodoResponseDto>>> getTodosDueToday() {
    try {
      List<Todo> todos = todoService.getTodosDueToday();
      List<TodoResponseDto> responseDtos = todos.stream()
          .map(TodoResponseDto::from)
          .collect(Collectors.toList());

      return ResponseEntity.ok(ApiResponse.success("Todos due today retrieved successfully", responseDtos));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to retrieve todos due today: " + e.getMessage()));
    }
  }

  // Get high priority todos
  @GetMapping("/high-priority")
  public ResponseEntity<ApiResponse<List<TodoResponseDto>>> getHighPriorityTodos() {
    try {
      List<Todo> todos = todoService.getHighPriorityTodos();
      List<TodoResponseDto> responseDtos = todos.stream()
          .map(TodoResponseDto::from)
          .collect(Collectors.toList());

      return ResponseEntity.ok(ApiResponse.success("High priority todos retrieved successfully", responseDtos));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to retrieve high priority todos: " + e.getMessage()));
    }
  }

  // Get todos by priority
  @GetMapping("/priority/{priority}")
  public ResponseEntity<ApiResponse<List<TodoResponseDto>>> getTodosByPriority(@PathVariable Integer priority) {
    try {
      List<Todo> todos = todoService.getTodosByPriority(priority);
      List<TodoResponseDto> responseDtos = todos.stream()
          .map(TodoResponseDto::from)
          .collect(Collectors.toList());

      return ResponseEntity.ok(ApiResponse.success("Todos retrieved successfully", responseDtos));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to retrieve todos: " + e.getMessage()));
    }
  }

  // Get statistics
  @GetMapping("/stats")
  public ResponseEntity<ApiResponse<Object>> getStatistics() {
    try {
      long totalTodos = todoService.getTotalTodoCount();
      long pendingTodos = todoService.getTodoCountByStatus(TodoStatus.PENDING);
      long inProgressTodos = todoService.getTodoCountByStatus(TodoStatus.IN_PROGRESS);
      long completedTodos = todoService.getTodoCountByStatus(TodoStatus.COMPLETED);
      long overdueTodos = todoService.getOverdueTodoCount();

      var stats = new Object() {
        public final long total = totalTodos;
        public final long pending = pendingTodos;
        public final long inProgress = inProgressTodos;
        public final long completed = completedTodos;
        public final long overdue = overdueTodos;
      };

      return ResponseEntity.ok(ApiResponse.success("Statistics retrieved successfully", stats));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to retrieve statistics: " + e.getMessage()));
    }
  }

  // Bulk operations
  @PatchMapping("/bulk/complete")
  public ResponseEntity<ApiResponse<List<TodoResponseDto>>> markMultipleAsCompleted(@RequestBody List<Long> ids) {
    try {
      List<Todo> todos = todoService.markMultipleAsCompleted(ids);
      List<TodoResponseDto> responseDtos = todos.stream()
          .map(TodoResponseDto::from)
          .collect(Collectors.toList());

      return ResponseEntity.ok(ApiResponse.success("Todos marked as completed successfully", responseDtos));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to mark todos as completed: " + e.getMessage()));
    }
  }

  @PatchMapping("/bulk/in-progress")
  public ResponseEntity<ApiResponse<List<TodoResponseDto>>> markMultipleAsInProgress(@RequestBody List<Long> ids) {
    try {
      List<Todo> todos = todoService.markMultipleAsInProgress(ids);
      List<TodoResponseDto> responseDtos = todos.stream()
          .map(TodoResponseDto::from)
          .collect(Collectors.toList());

      return ResponseEntity.ok(ApiResponse.success("Todos marked as in progress successfully", responseDtos));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to mark todos as in progress: " + e.getMessage()));
    }
  }

  @DeleteMapping("/bulk")
  public ResponseEntity<ApiResponse<Void>> deleteMultipleTodos(@RequestBody List<Long> ids) {
    try {
      todoService.deleteMultipleTodos(ids);
      return ResponseEntity.ok(ApiResponse.success("Todos deleted successfully"));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.internalError("Failed to delete todos: " + e.getMessage()));
    }
  }
}
