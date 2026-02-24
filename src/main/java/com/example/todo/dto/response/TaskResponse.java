package com.example.todo.dto.response;

import com.example.todo.Enum.TaskStatus;
import com.example.todo.Enum.TaskType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private TaskType type;
    private LocalDateTime creationDate;
    private LocalDateTime completionDate;
}
