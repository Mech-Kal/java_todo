package com.example.todo.transformer;

import com.example.todo.dto.request.TaskRequest;
import com.example.todo.dto.response.TaskResponse;
import com.example.todo.model.Task;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class TaskTransformer {
    public static Task TaskRequestToTask(TaskRequest taskRequest){
        return Task.builder()
                .title(taskRequest.getTitle())
                .description(taskRequest.getDescription())
                .build();
    }

    public static TaskResponse taskToTaskResponse(Task task) {

        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .creationDate(task.getCreationDate())
                .completionDate(task.getCompletionDate())
                .build();
    }

}
