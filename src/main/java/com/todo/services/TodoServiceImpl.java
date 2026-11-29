package com.todo.services;

import com.todo.data.models.Todo;
import com.todo.data.repositories.TodoRepository;
import com.todo.dtos.request.TodoRequest;
import com.todo.dtos.response.TodoResponse;
import com.todo.exceptions.TodoNotFound;
import com.todo.utils.TodoMapper;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class TodoServiceImpl implements TodoService{
    private final TodoRepository todoRepository;

    @Override
    public TodoResponse createTodo(TodoRequest request){
        Todo todo = new Todo();
        TodoMapper.createTodo(todo,request);
        todoRepository.save(todo);

        TodoResponse response = new TodoResponse();
        TodoMapper.createTodo(todo, response);
        return response;

    }


    @Override
    public TodoResponse viewAllTodos(TodoRequest request, String id){
        Todo todo = todoRepository.FindById(id).orElseT"todo not found"))
    }




}
