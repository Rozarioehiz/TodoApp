package com.todo.controllers;


import com.todo.dtos.request.TodoRequest;
import com.todo.dtos.response.TodoResponse;
import com.todo.services.TodoService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/todos")
@AllArgsConstructor

public class TodoController {

    private final TodoService todoService;

    @PostMapping("/creatTodo")
   private ResponseEntity<TodoResponse> createTodo(@RequestBody TodoRequest request) {
        TodoResponse response = todoService.createTodo(request);
        return ResponseEntity.ok(response);

    }

    @PutMapping("/updateTodo")
    private ResponseEntity<TodoResponse> updateTodo(@RequestParam String id){
        TodoResponse response = todoService.updateTodo(id);
        return  ResponseEntity.ok(response);

    }

    @GetMapping("/viewTodo")
    private ResponseEntity<TodoResponse> viewTodo( @RequestParam String id){
        TodoResponse response = todoService.viewTodo(id);
        return ResponseEntity.ok(response);
    }


    @DeleteMapping("/deleteTodo")
    private ResponseEntity<TodoResponse>deleteTodo(@RequestParam String id){
        TodoResponse response = todoService.deleteTodo(id);
        return ResponseEntity.ok(response);
    }




}