package com.example.springtodo.repository;

import com.example.springtodo.model.Todo;
import com.example.springtodo.model.TodoStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Todo entity operations
 */
@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {

    // Find todos by status
    List<Todo> findByStatus(TodoStatus status);

    // Find todos by status with pagination
    Page<Todo> findByStatus(TodoStatus status, Pageable pageable);

    // Find todos by priority
    List<Todo> findByPriority(Integer priority);

    // Find todos by status and priority
    List<Todo> findByStatusAndPriority(TodoStatus status, Integer priority);

    // Find todos by title containing (case-insensitive)
    List<Todo> findByTitleContainingIgnoreCase(String title);

    // Find todos by description containing (case-insensitive)
    List<Todo> findByDescriptionContainingIgnoreCase(String description);

    // Find todos by title or description containing (case-insensitive)
    @Query("SELECT t FROM Todo t WHERE LOWER(t.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(t.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Todo> findByTitleOrDescriptionContainingIgnoreCase(@Param("keyword") String keyword);

    // Find todos by title or description containing (case-insensitive) with
    // pagination
    @Query("SELECT t FROM Todo t WHERE LOWER(t.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(t.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Todo> findByTitleOrDescriptionContainingIgnoreCase(@Param("keyword") String keyword, Pageable pageable);

    // Find completed todos
    List<Todo> findByStatusOrderByCompletedAtDesc(TodoStatus status);

    // Find overdue todos (due date is in the past and not completed)
    @Query("SELECT t FROM Todo t WHERE t.dueDate < :currentTime AND t.status != 'COMPLETED'")
    List<Todo> findOverdueTodos(@Param("currentTime") LocalDateTime currentTime);

    // Find todos due today
    @Query("SELECT t FROM Todo t WHERE DATE(t.dueDate) = DATE(:today) AND t.status != 'COMPLETED'")
    List<Todo> findTodosDueToday(@Param("today") LocalDateTime today);

    // Find todos due within a date range
    @Query("SELECT t FROM Todo t WHERE t.dueDate BETWEEN :startDate AND :endDate")
    List<Todo> findTodosByDueDateRange(@Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate);

    // Find todos created within a date range
    @Query("SELECT t FROM Todo t WHERE t.createdAt BETWEEN :startDate AND :endDate")
    List<Todo> findTodosByCreatedDateRange(@Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate);

    // Find todos by status with sorting
    List<Todo> findByStatusOrderByCreatedAtDesc(TodoStatus status);

    List<Todo> findByStatusOrderByPriorityAsc(TodoStatus status);

    List<Todo> findByStatusOrderByDueDateAsc(TodoStatus status);

    // Find todos with pagination and sorting
    Page<Todo> findByStatusOrderByCreatedAtDesc(TodoStatus status, Pageable pageable);

    Page<Todo> findByStatusOrderByPriorityAsc(TodoStatus status, Pageable pageable);

    Page<Todo> findByStatusOrderByDueDateAsc(TodoStatus status, Pageable pageable);

    // Find high priority todos
    @Query("SELECT t FROM Todo t WHERE t.priority = 1 AND t.status != 'COMPLETED' ORDER BY t.dueDate ASC")
    List<Todo> findHighPriorityTodos();

    // Find todos by multiple statuses
    @Query("SELECT t FROM Todo t WHERE t.status IN :statuses ORDER BY t.priority ASC, t.dueDate ASC")
    List<Todo> findByStatusInOrderByPriorityAndDueDate(@Param("statuses") List<TodoStatus> statuses);

    // Count todos by status
    long countByStatus(TodoStatus status);

    // Count todos by priority
    long countByPriority(Integer priority);

    // Count overdue todos
    @Query("SELECT COUNT(t) FROM Todo t WHERE t.dueDate < :currentTime AND t.status != 'COMPLETED'")
    long countOverdueTodos(@Param("currentTime") LocalDateTime currentTime);

    // Find todos with no due date
    List<Todo> findByDueDateIsNull();

    // Find todos with due date
    List<Todo> findByDueDateIsNotNull();

    // Find todos by status and due date range
    @Query("SELECT t FROM Todo t WHERE t.status = :status AND t.dueDate BETWEEN :startDate AND :endDate ORDER BY t.dueDate ASC")
    List<Todo> findByStatusAndDueDateRange(@Param("status") TodoStatus status,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate);

    // Find recently completed todos
    @Query("SELECT t FROM Todo t WHERE t.status = 'COMPLETED' AND t.completedAt >= :since ORDER BY t.completedAt DESC")
    List<Todo> findRecentlyCompletedTodos(@Param("since") LocalDateTime since);

    // Find todos by title exact match (case-insensitive)
    Optional<Todo> findByTitleIgnoreCase(String title);

    // Check if todo exists by title (case-insensitive)
    boolean existsByTitleIgnoreCase(String title);

    // Find todos by multiple criteria
    @Query("SELECT t FROM Todo t WHERE " +
            "(:status IS NULL OR t.status = :status) AND " +
            "(:priority IS NULL OR t.priority = :priority) AND " +
            "(:keyword IS NULL OR LOWER(t.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(t.description) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Todo> findByMultipleCriteria(@Param("status") TodoStatus status,
            @Param("priority") Integer priority,
            @Param("keyword") String keyword);

    // Find todos by multiple criteria with pagination
    @Query("SELECT t FROM Todo t WHERE " +
            "(:status IS NULL OR t.status = :status) AND " +
            "(:priority IS NULL OR t.priority = :priority) AND " +
            "(:keyword IS NULL OR LOWER(t.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(t.description) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Todo> findByMultipleCriteria(@Param("status") TodoStatus status,
            @Param("priority") Integer priority,
            @Param("keyword") String keyword,
            Pageable pageable);
}
