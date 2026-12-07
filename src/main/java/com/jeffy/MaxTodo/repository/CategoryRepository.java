package com.jeffy.MaxTodo.repository;

import com.jeffy.MaxTodo.entity.Category;
import com.jeffy.MaxTodo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category , Long> {
    boolean existsByCategoryName(String categoryName);
    List<Category> findByUserOrderByCategoryNameAsc(User user);
}
