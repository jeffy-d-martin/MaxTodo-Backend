package com.jeffy.MaxTodo.dto.request;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NewTodoTaskRequest {
    private String todoTask;
    private Long categoryId;
}
