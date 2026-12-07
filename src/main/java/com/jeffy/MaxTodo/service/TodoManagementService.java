package com.jeffy.MaxTodo.service;

import com.jeffy.MaxTodo.dto.request.*;
import com.jeffy.MaxTodo.dto.response.*;
import com.jeffy.MaxTodo.entity.Category;
import com.jeffy.MaxTodo.entity.TodoTask;
import com.jeffy.MaxTodo.entity.User;
import com.jeffy.MaxTodo.repository.TaskRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import com.jeffy.MaxTodo.repository.CategoryRepository;
import com.jeffy.MaxTodo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TodoManagementService {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    public TodoManagementService(CategoryRepository categoryRepository, UserRepository userRepository, TaskRepository taskRepository) {
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
    }

    public NewTodoCategoryResponse createCategory(NewTodoCategoryRequest newTodoCategoryRequest) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User currentUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        String categoryName = newTodoCategoryRequest.getTodoCategory().toLowerCase().trim();



        Category category = Category.builder()
                .categoryName(categoryName)
                .user(currentUser)
                .build();

        categoryRepository.save(category);
        return new NewTodoCategoryResponse("Saved");
    }

    public List<CategoryResponse> getAllCategories() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User currentUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return categoryRepository.findByUserOrderByCategoryNameAsc(currentUser)
                .stream()
                .map(category -> new CategoryResponse(category.getCategoryId(), category.getCategoryName()))
                .toList();
    }

    public NewTodoTaskResponse createTask(NewTodoTaskRequest newTodoTaskRequest){
        String task = newTodoTaskRequest.getTodoTask().toLowerCase();
        Long categoryId = newTodoTaskRequest.getCategoryId();
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        if(taskRepository.existsByCategoryAndTaskName(category , task)){
            return new NewTodoTaskResponse("Exits");
        }


        TodoTask todoTask = new TodoTask();
        todoTask.setTaskName(task);
        todoTask.setCategory(category);

        taskRepository.save(todoTask);
        return new NewTodoTaskResponse("Saved");
    }

    public List<TaskResponse> getAllTask(TaskRequest taskRequest){
        List<TaskResponse> tasks = new ArrayList<>();
        Category category = new Category();
        category.setCategoryId(taskRequest.getCategoryId());
        List<TodoTask> todoTasks = taskRepository.findByCategory(category);
        for(TodoTask todoTask : todoTasks){
            TaskResponse taskResponse = new TaskResponse();
            taskResponse.setTaskName(todoTask.getTaskName());
            taskResponse.setTaskId(todoTask.getTaskId());
            taskResponse.setCompleted(todoTask.isCompleted());
            tasks.add(taskResponse);
        }

        return tasks;
    }

    public UpdateTodoResponse updateTaskName(Long taskId , UpdateTaskNameRequest updateTaskNameRequest){
        TodoTask task = taskRepository.findById(taskId).orElseThrow(() ->
                new IllegalArgumentException("No Task"));
        task.setTaskName(updateTaskNameRequest.getTaskName());
        taskRepository.save(task);
        return new UpdateTodoResponse("saved");
    }

    public UpdateTodoResponse deleteTask(Long taskId){
        TodoTask task = taskRepository.findById(taskId).orElseThrow(
                () -> new IllegalArgumentException("Not found")
        );
        taskRepository.delete(task);
        return new UpdateTodoResponse("Deleted");
    }

    public ToggleResponse updateCompleteTask(Long taskId , ToggleRequest toggleRequest){
        TodoTask task = taskRepository.findById(taskId).orElseThrow(
                () -> new IllegalArgumentException("Not found")
        );
        if(toggleRequest.isCompleted()){
            task.setCompleted(true);
        }else{
            task.setCompleted(false);
        }

        taskRepository.save(task);
        return new ToggleResponse("toggled");
    }

    public Response updateCategory(UpdateCategoryRequest updateCategoryRequest){
        Category category = categoryRepository.findById(updateCategoryRequest.getCategoryId()).orElseThrow(
                () -> new IllegalArgumentException("Not found")
        );
        category.setCategoryName(updateCategoryRequest.getCategoryName());
        categoryRepository.save(category);
        return new Response("updated");
    }

    public Response deleteCategory(DeleteCategoryRequest deleteCategoryRequest){
        categoryRepository.deleteById(deleteCategoryRequest.getCategoryId());
        return new Response("deleted");
    }
}
