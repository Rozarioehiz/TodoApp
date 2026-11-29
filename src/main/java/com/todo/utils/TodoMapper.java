package com.todo.utils;

import com.todo.data.models.Todo;
import com.todo.dtos.request.TodoRequest;
import com.todo.dtos.response.TodoResponse;

public class TodoMapper {
   public static void createTodo(TodoRequest request){
       Todo todo = new Todo();
       todo.setTitle(request.getTitle());
       todo.setDescription(request.getDescription());

   }
   public static void createTodo(Todo todo , TodoResponse response){
       response.setId(todo.getId());
       response.setCompleted(true);
       response.setDescription(todo.getDescription());
       response.setTitle(todo.getTitle());
   }

   public
}
