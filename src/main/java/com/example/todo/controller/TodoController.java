package com.example.todo.controller;


import com.example.todo.dto.request.TaskRange;
import com.example.todo.dto.request.TaskRequest;
import com.example.todo.dto.response.TaskMapping;
import com.example.todo.dto.response.TaskResponse;
import com.example.todo.model.Task;
import com.example.todo.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/todo")
public class TodoController {
    @Autowired
    TodoService todoService;

    @GetMapping("/completedTasks")
    public TaskResponse CompletedTasks(@RequestBody TaskRange range){
        return todoService.CompletedTask(range);
    }

    @GetMapping("/maping")
    public TaskMapping Mapped(@RequestBody TaskRange tr){
        return todoService.mapped(tr);
    }

    @PostMapping("/add_task")
    public TaskResponse AddTask (@RequestBody TaskRequest newtask){
        return todoService.AddTask(newtask);
    }

    @GetMapping("/get_Task")
    public List<TaskResponse> GetTasks(){
        return todoService.getTasks();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id) {
        String respose = todoService.deleteTask(id);
        return ResponseEntity.ok(respose);
    }

    @PutMapping("/update/{id}")
    public TaskResponse updateTask(
            @PathVariable Long id,
            @RequestBody TaskRequest taskRequest) {
        return todoService.updateTask(id, taskRequest);
    }
    @PutMapping("/in_progress/{id}")
    public TaskResponse TaskInProgress(
            @PathVariable Long id) {
        return todoService.InProgress(id);
    }

    @PutMapping("/completed_task/{id}")
    public TaskResponse CompletedTask(
            @PathVariable Long id) {
        return todoService.CompletedTask(id);
    }

}
