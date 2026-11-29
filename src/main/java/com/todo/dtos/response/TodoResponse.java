package com.todo.dtos.response;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class TodoResponse {
    @Id
    private  String id;
    private String title;
    private String description;
    private boolean isCompleted;
}
