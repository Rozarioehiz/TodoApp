package com.todo.services;

import com.todo.data.models.Todo;
import com.todo.data.repositories.TodoRepository;
import com.todo.dtos.request.TodoRequest;
import com.todo.dtos.response.TodoResponse;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public interface TodoService {
    TodoResponse createTodo(TodoRequest request);

    TodoResponse viewTodo(TodoRequest request, String id);

    TodoResponse updateTodo( String id);

    TodoResponse deleteTodo(String id);
}
