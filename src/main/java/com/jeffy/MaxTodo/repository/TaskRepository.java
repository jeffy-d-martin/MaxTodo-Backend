package com.jeffy.MaxTodo.repository;

import com.jeffy.MaxTodo.entity.Category;
import com.jeffy.MaxTodo.entity.TodoTask;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<TodoTask , Long> {
    boolean existsByCategoryAndTaskName(Category category, String taskName);
    List<TodoTask> findByCategory(Category category);
    long count();
    long countByIsCompletedTrue();
}
