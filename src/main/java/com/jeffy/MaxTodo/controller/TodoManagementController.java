package com.jeffy.MaxTodo.controller;

import com.jeffy.MaxTodo.dto.request.*;
import com.jeffy.MaxTodo.dto.response.*;
import com.jeffy.MaxTodo.service.TodoManagementService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/application")
public class TodoManagementController {

    private final TodoManagementService todoManagementService;

    public TodoManagementController(TodoManagementService todoManagementService) {
        this.todoManagementService = todoManagementService;
    }

    @PostMapping("/create")
    public ResponseEntity<NewTodoCategoryResponse> createCategory(@RequestBody NewTodoCategoryRequest newTodoCategoryRequest){
        return ResponseEntity.status(HttpStatus.OK).body(todoManagementService.createCategory(newTodoCategoryRequest));
    }

    @GetMapping("/categories")
    public ResponseEntity<List<CategoryResponse>> getAllCategories() {
        return ResponseEntity.ok(todoManagementService.getAllCategories());
    }

    @PostMapping("/taskcreate")
    public  ResponseEntity<NewTodoTaskResponse> createTask(@RequestBody NewTodoTaskRequest newTodoTaskRequest){
        return ResponseEntity.status(HttpStatus.OK).body(todoManagementService.createTask(newTodoTaskRequest));
    }

    @PostMapping("/tasks")
    public ResponseEntity<List<TaskResponse>> getAllTask(@RequestBody TaskRequest taskRequest){
        return ResponseEntity.ok(todoManagementService.getAllTask(taskRequest));
    }

    @PutMapping("/task/{taskId}")
    public ResponseEntity<UpdateTodoResponse> updateTaskName(
            @PathVariable Long taskId,
            @RequestBody UpdateTaskNameRequest request
    ) {
        return ResponseEntity.ok(todoManagementService.updateTaskName(taskId, request));
    }

    @DeleteMapping("/task/delete/{taskId}")
    public ResponseEntity<UpdateTodoResponse> deleteTask(@PathVariable Long taskId){
        return ResponseEntity.ok(todoManagementService.deleteTask(taskId));
    }

    @PatchMapping("/task/{taskId}/toggle")
    public ResponseEntity<ToggleResponse> toggleTaskStatus(@PathVariable Long taskId , @RequestBody ToggleRequest toggleRequest) {
        return ResponseEntity.ok(todoManagementService.updateCompleteTask(taskId , toggleRequest));
    }

    @PutMapping("/categories/update")
    public ResponseEntity<Response> updateCategory(@RequestBody UpdateCategoryRequest updateCategoryRequest){
        return ResponseEntity.ok(todoManagementService.updateCategory(updateCategoryRequest));
    }

    @DeleteMapping("/categories/delete")
    public ResponseEntity<Response> deleteCategory(@RequestBody DeleteCategoryRequest deleteCategoryRequest){
        return ResponseEntity.ok(todoManagementService.deleteCategory(deleteCategoryRequest));
    }
}
