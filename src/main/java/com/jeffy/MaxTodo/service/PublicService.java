package com.jeffy.MaxTodo.service;

import com.jeffy.MaxTodo.dto.response.SucessComptedResponse;
import com.jeffy.MaxTodo.repository.CategoryRepository;
import com.jeffy.MaxTodo.repository.TaskRepository;
import com.jeffy.MaxTodo.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class PublicService {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    public PublicService(UserRepository userRepository, TaskRepository taskRepository) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
    }

    public Long countUsers(){
        return userRepository.countTotalUsers();
    }

    public SucessComptedResponse getSucessRate(){
        Long totalTasks = taskRepository.count();
        Long completedTasks = taskRepository.countByIsCompletedTrue();
        double successRate = (totalTasks == 0) ? 0.0 : ((double) completedTasks / totalTasks) * 100;
        return new SucessComptedResponse(successRate);
    }

}
