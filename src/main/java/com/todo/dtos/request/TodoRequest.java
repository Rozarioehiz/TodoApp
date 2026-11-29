package com.todo.dtos.request;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class TodoRequest {
    @Id
    private String title;
    private boolean isCompleted;
    private  String description;


}
