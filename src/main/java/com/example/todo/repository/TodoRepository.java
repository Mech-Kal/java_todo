package com.example.todo.repository;

import com.example.todo.Enum.TaskStatus;
import com.example.todo.model.Task;
import jdk.jshell.Snippet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TodoRepository extends JpaRepository<Task, Long> {
    List<Task> findByTaskStatusAndCompletionDateBetween(TaskStatus status,
                                                            LocalDateTime Start,
                                                            LocalDateTime End);
    List<Task> findByCompletionDateBetween(
            LocalDateTime Start,
                                                        LocalDateTime End);
}
