# Spring Todo API Testing Guide

## Prerequisites
1. Start the application: `mvn spring-boot:run`
2. Application will be available at: `http://localhost:8080`
3. Use any REST client (Postman, curl, Insomnia, etc.)

## Base URL
```
http://localhost:8080/api/todos
```

---

## 1. Create Todo (POST)

### Create a basic todo
```bash
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Learn Spring Boot",
    "description": "Complete Spring Boot tutorial and build a todo API",
    "status": "PENDING",
    "priority": 1,
    "dueDate": "2024-01-15T10:00:00"
  }'
```

### Create a high priority todo
```bash
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Fix critical bug",
    "description": "Fix the authentication bug in production",
    "status": "IN_PROGRESS",
    "priority": 1,
    "dueDate": "2024-01-10T09:00:00"
  }'
```

### Create a todo without due date
```bash
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Read documentation",
    "description": "Read Spring Boot documentation",
    "status": "PENDING",
    "priority": 3
  }'
```

---

## 2. Get All Todos (GET)

### Get all todos (paginated)
```bash
curl -X GET "http://localhost:8080/api/todos?page=0&size=5&sort=createdAt,desc"
```

### Get all todos (non-paginated)
```bash
curl -X GET http://localhost:8080/api/todos/all
```

### Get todos with custom pagination
```bash
curl -X GET "http://localhost:8080/api/todos?page=0&size=3&sort=priority,asc"
```

---

## 3. Get Todo by ID (GET)

```bash
curl -X GET http://localhost:8080/api/todos/1
```

---

## 4. Update Todo (PUT)

```bash
curl -X PUT http://localhost:8080/api/todos/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Learn Spring Boot - Updated",
    "description": "Complete Spring Boot tutorial and build a todo API - Updated description",
    "status": "IN_PROGRESS",
    "priority": 2,
    "dueDate": "2024-01-20T10:00:00"
  }'
```

---

## 5. Delete Todo (DELETE)

```bash
curl -X DELETE http://localhost:8080/api/todos/1
```

---

## 6. Status Management

### Get todos by status
```bash
curl -X GET http://localhost:8080/api/todos/status/PENDING
curl -X GET http://localhost:8080/api/todos/status/IN_PROGRESS
curl -X GET http://localhost:8080/api/todos/status/COMPLETED
```

### Get todos by status with pagination
```bash
curl -X GET "http://localhost:8080/api/todos/status/PENDING/page?page=0&size=5"
```

### Update todo status
```bash
curl -X PATCH "http://localhost:8080/api/todos/1/status?status=COMPLETED"
```

### Mark todo as completed
```bash
curl -X PATCH http://localhost:8080/api/todos/1/complete
```

### Mark todo as in progress
```bash
curl -X PATCH http://localhost:8080/api/todos/1/in-progress
```

### Cancel todo
```bash
curl -X PATCH http://localhost:8080/api/todos/1/cancel
```

---

## 7. Search Operations

### Search todos by keyword
```bash
curl -X GET "http://localhost:8080/api/todos/search?keyword=Spring"
curl -X GET "http://localhost:8080/api/todos/search?keyword=bug"
curl -X GET "http://localhost:8080/api/todos/search?keyword=documentation"
```

### Search with pagination
```bash
curl -X GET "http://localhost:8080/api/todos/search/page?keyword=Spring&page=0&size=5"
```

---

## 8. Priority Operations

### Get todos by priority
```bash
curl -X GET http://localhost:8080/api/todos/priority/1
curl -X GET http://localhost:8080/api/todos/priority/2
curl -X GET http://localhost:8080/api/todos/priority/3
```

### Get high priority todos
```bash
curl -X GET http://localhost:8080/api/todos/high-priority
```

---

## 9. Date-Based Operations

### Get overdue todos
```bash
curl -X GET http://localhost:8080/api/todos/overdue
```

### Get todos due today
```bash
curl -X GET http://localhost:8080/api/todos/due-today
```

---

## 10. Statistics

### Get todo statistics
```bash
curl -X GET http://localhost:8080/api/todos/stats
```

---

## 11. Bulk Operations

### Mark multiple todos as completed
```bash
curl -X PATCH http://localhost:8080/api/todos/bulk/complete \
  -H "Content-Type: application/json" \
  -d '[1, 2, 3]'
```

### Mark multiple todos as in progress
```bash
curl -X PATCH http://localhost:8080/api/todos/bulk/in-progress \
  -H "Content-Type: application/json" \
  -d '[1, 2]'
```

### Delete multiple todos
```bash
curl -X DELETE http://localhost:8080/api/todos/bulk \
  -H "Content-Type: application/json" \
  -d '[1, 2, 3]'
```

---

## 12. Error Testing

### Test validation errors
```bash
# Missing title
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{
    "description": "Test without title",
    "status": "PENDING",
    "priority": 1
  }'

# Invalid priority
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test todo",
    "description": "Test description",
    "status": "PENDING",
    "priority": 5
  }'

# Title too long
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{
    "title": "This is a very long title that exceeds the maximum allowed length of 255 characters and should trigger a validation error because it is way too long and contains more than 255 characters which is the limit set in the validation annotations",
    "description": "Test description",
    "status": "PENDING",
    "priority": 1
  }'
```

### Test not found errors
```bash
# Get non-existent todo
curl -X GET http://localhost:8080/api/todos/999

# Update non-existent todo
curl -X PUT http://localhost:8080/api/todos/999 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Non-existent todo",
    "description": "This should fail",
    "status": "PENDING",
    "priority": 1
  }'
```

---

## 13. Complete Test Scenario

### Step 1: Create multiple todos
```bash
# Create todo 1
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Setup development environment",
    "description": "Install Java, Maven, and IDE",
    "status": "PENDING",
    "priority": 1,
    "dueDate": "2024-01-10T09:00:00"
  }'

# Create todo 2
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Learn Spring Boot basics",
    "description": "Understand Spring Boot fundamentals",
    "status": "PENDING",
    "priority": 2,
    "dueDate": "2024-01-15T10:00:00"
  }'

# Create todo 3
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Build REST API",
    "description": "Create REST endpoints for todo management",
    "status": "IN_PROGRESS",
    "priority": 1,
    "dueDate": "2024-01-20T14:00:00"
  }'
```

### Step 2: Get all todos
```bash
curl -X GET http://localhost:8080/api/todos/all
```

### Step 3: Search for specific todos
```bash
curl -X GET "http://localhost:8080/api/todos/search?keyword=Spring"
```

### Step 4: Get todos by status
```bash
curl -X GET http://localhost:8080/api/todos/status/PENDING
curl -X GET http://localhost:8080/api/todos/status/IN_PROGRESS
```

### Step 5: Update a todo
```bash
curl -X PUT http://localhost:8080/api/todos/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Setup development environment - Updated",
    "description": "Install Java, Maven, and IDE - Completed",
    "status": "COMPLETED",
    "priority": 1,
    "dueDate": "2024-01-10T09:00:00"
  }'
```

### Step 6: Get statistics
```bash
curl -X GET http://localhost:8080/api/todos/stats
```

### Step 7: Mark multiple todos as completed
```bash
curl -X PATCH http://localhost:8080/api/todos/bulk/complete \
  -H "Content-Type: application/json" \
  -d '[2, 3]'
```

### Step 8: Final statistics
```bash
curl -X GET http://localhost:8080/api/todos/stats
```

---

## 14. H2 Database Console

Access the H2 database console at: `http://localhost:8080/h2-console`

**Connection Details:**
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`

---

## 15. Expected Response Format

All API responses follow this format:
```json
{
  "success": true,
  "message": "Operation successful",
  "data": { ... },
  "timestamp": "2024-01-10T10:00:00",
  "status": 200
}
```

Error responses:
```json
{
  "success": false,
  "message": "Error message",
  "data": null,
  "timestamp": "2024-01-10T10:00:00",
  "status": 400
}
```

---

## Tips for Testing

1. **Start with basic CRUD operations** to ensure the foundation works
2. **Test validation** by sending invalid data
3. **Test error scenarios** with non-existent IDs
4. **Use the H2 console** to verify data persistence
5. **Test pagination** with different page sizes
6. **Test search functionality** with various keywords
7. **Verify status transitions** work correctly
8. **Test bulk operations** with multiple IDs

Happy testing! 🚀
