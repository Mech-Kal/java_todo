package com.example.todo.dto.request;


import com.example.todo.Enum.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaskRange {
    private LocalDateTime startDate;
    private LocalDateTime endDate;

}
