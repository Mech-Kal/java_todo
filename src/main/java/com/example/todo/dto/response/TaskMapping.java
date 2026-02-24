package com.example.todo.dto.response;


import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskMapping {
    public List<TaskResponse> official;
    public List<TaskResponse> unofficial;

}
