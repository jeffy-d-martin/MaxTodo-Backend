package com.jeffy.MaxTodo.dto.request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ToggleRequest {
    private boolean completed;
}
