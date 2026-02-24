package com.example.todo.model;

import com.example.todo.Enum.TaskStatus;
import com.example.todo.Enum.TaskType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.Date;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    @Enumerated(EnumType.ORDINAL)
    private TaskStatus status;
    private TaskType tyoe;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime creationDate;
    private LocalDateTime completionDate;
}

