//package com.todo.controllers;
//
//
//import com.todo.data.models.Todo;
//import com.todo.dtos.response.ApiResponse;
//import com.todo.services.TodoService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("api/todos")
//public class TodoController {
// @Autowired
//    private TodoService todoService;
//
// @GetMapping
//    public ResponseEntity<List<Todo>> getAll(){
//     return  new ResponseEntity<>(todoService.getAll(), HttpStatus.OK );
// }
//
//
// @GetMapping("/{id}")
//    public ResponseEntity<?>getById(new ApiResponse String id){
//     try{
//         return new ResponseEntity<>(todoService.getById(id),HttpStatus.OK);
//     }catch(Exception e){
//         return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
//     }
// }
//
// @PostMapping
//    public ResponseEntity<Todo> create()
//
//}
