package com.jeffy.MaxTodo.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "todo_task")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TodoTask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "task_id")
    private Long taskId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(name = "task_name", nullable = false)
    private String taskName;

    @Column(name = "is_completed", nullable = false)
    @Builder.Default
    private boolean isCompleted = false;
}