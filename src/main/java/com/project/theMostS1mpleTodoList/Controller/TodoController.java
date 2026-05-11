package com.project.theMostS1mpleTodoList.Controller;

import com.project.theMostS1mpleTodoList.Service.Services;
import com.project.theMostS1mpleTodoList.Service.TodoRequest;
import com.project.theMostS1mpleTodoList.Service.TodoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/todo")
@RequiredArgsConstructor

public class TodoController {
    private final Services services;
    @PostMapping
    //Creat
    public TodoResponse creatTodo(@RequestBody TodoRequest request){
        return services.createTodo(request);
    }
    //Read
    @GetMapping(path = "/{id}")
    public TodoResponse getTodo(@PathVariable Long id) {
        return services.readTodo(id);
    }
    //Update
    @PutMapping(path = "/{id}")
    public TodoResponse updateTodo(TodoRequest request,@PathVariable Long id){
        return services.updateTodo(request, id);
    }
    //Delete
    @DeleteMapping(path = "/{id}")
    public void deleteTodo(@PathVariable Long id){
        services.deleteTodo(id);
    }

}
