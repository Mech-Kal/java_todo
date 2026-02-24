package com.example.todo.service;

import com.example.todo.Enum.TaskStatus;
import com.example.todo.dto.request.TaskRange;
import com.example.todo.dto.request.TaskRequest;
import com.example.todo.dto.response.TaskMapping;
import com.example.todo.dto.response.TaskResponse;
import com.example.todo.exception.TaskNotFoundException;
import com.example.todo.model.Task;
import com.example.todo.repository.TodoRepository;
import com.example.todo.transformer.TaskTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.example.todo.Enum.TaskStatus.Completed;
import static com.example.todo.Enum.TaskType.Official;

@Service
public class TodoService {
    @Autowired
    TodoRepository todoRepository;

    public TaskResponse AddTask(TaskRequest newtask) {
        Task task = TaskTransformer.TaskRequestToTask(newtask);
        task.setStatus(TaskStatus.Pending);
        Task saved = todoRepository.save(task);
        TaskResponse taskResponse = TaskTransformer.taskToTaskResponse(saved);

        return taskResponse;
    }

    public List<TaskResponse> getTasks() {
        List<Task> tasks = todoRepository.findAll();
        List<TaskResponse> responses = new ArrayList<>();
        for(Task task: tasks){
            TaskResponse taskResponse = TaskTransformer.taskToTaskResponse(task);
            responses.add(taskResponse);
        }
        return responses;
    }

    public String deleteTask(Long id) {
        if (!todoRepository.existsById(id)) {
            throw new TaskNotFoundException("Task not found with id: " + id);
            //return "Task not found with id: " + id;
        }
        todoRepository.deleteById(id);
        return "Task deleted successfully";
    }

    public TaskResponse updateTask(Long id, TaskRequest taskRequest) {

        Optional<Task> option = todoRepository.findById(id);
        if(option.isEmpty()){
            throw new TaskNotFoundException("Task not found with id: " + id);
        }
        Task task = option.get();
        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());

        Task updatedTask = todoRepository.save(task);

        return TaskTransformer.taskToTaskResponse(updatedTask);
    }

    public TaskResponse InProgress(Long id) {
        Optional<Task> option = todoRepository.findById(id);
        if(option.isEmpty()){
            throw new TaskNotFoundException("Task not found with id: " + id);
        }
        Task task = option.get();
        if (task.getStatus() == Completed) {
            throw new RuntimeException("Task is already completed");
        }
        task.setStatus(TaskStatus.In_progress);
        Task updatedTask = todoRepository.save(task);
        return TaskTransformer.taskToTaskResponse(updatedTask);
    }

    public TaskResponse CompletedTask(Long id) {
        Optional<Task> option = todoRepository.findById(id);
        if(option.isEmpty()){
            throw new TaskNotFoundException("Task not found with id: " + id);
        }
        Task task = option.get();
        if (task.getStatus() == Completed) {
            throw new RuntimeException("Task is already completed");
        }
        if (task.getStatus() == TaskStatus.Pending) {
            throw new RuntimeException("Task is pending not in pricess ");
        }
        task.setStatus(Completed);
        task.setCompletionDate(LocalDateTime.now());
        Task updatedTask = todoRepository.save(task);
        return TaskTransformer.taskToTaskResponse(updatedTask);
    }

    public List<TaskResponse> CompletedTasks(LocalDateTime start, LocalDateTime end){
        TaskStatus status = Completed;
        List<Task> tasks = todoRepository.findByTaskStatusAndCompletionDateBetween(status,start, end);

        List<TaskResponse> responses = new ArrayList<>();
        for(Task task: tasks){
            TaskResponse taskResponse = TaskTransformer.taskToTaskResponse(task);
            responses.add(taskResponse);
        }
        return responses;

    }

    public TaskMapping mapped(TaskRange tr) {
        List<Task> tasks = todoRepository.findByCompletionDateBetween(start, end);

        List<TaskResponse> responses = new ArrayList<>();
        for(Task task: tasks){
            TaskResponse taskResponse = TaskTransformer.taskToTaskResponse(task);
            responses.add(taskResponse);
        }
        TaskMapping taskResponse = new TaskMapping();
        for(TaskResponse response: responses){
            if(response.getType() == Official){
                taskResponse.official.add(response);
            }else{
                taskResponse.official.add(response);
            }
        }

        return taskResponse;

    }
}
