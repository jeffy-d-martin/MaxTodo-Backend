package com.jeffy.MaxTodo.repository;

import com.jeffy.MaxTodo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT COUNT(u.userId) FROM User u")
    long countTotalUsers();
    boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);
}
