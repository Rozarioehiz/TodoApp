package com.todo.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class Todo {
    @Id
    private  String id;
    private String title;
    private String description;
    private boolean isCompleted;
}
