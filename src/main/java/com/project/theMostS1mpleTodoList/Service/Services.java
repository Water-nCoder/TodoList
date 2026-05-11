package com.project.theMostS1mpleTodoList.Service;

import com.project.theMostS1mpleTodoList.Models.Todo;
import com.project.theMostS1mpleTodoList.Repository.Repo;
import lombok.Builder;
import lombok.RequiredArgsConstructor;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Builder
@org.springframework.stereotype.Service
@RequiredArgsConstructor

public class Services {
    public final Repo repo;
//Crud


    public TodoResponse createTodo(TodoRequest todoRequest){
        Todo todoNew = new Todo();
        todoRequest.getTimeStart();
        todoRequest.getTimeEnd();
        todoRequest.getTitle();
        todoRequest.getContent();

        repo.save(todoNew);

        return new TodoResponse(todoNew);
    }



    public TodoResponse readTodo(Long id){
        Todo todo = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found!"));

        return new TodoResponse(todo);
    }



    public TodoResponse updateTodo(TodoRequest todoRequest, Long id){
        Todo todo = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        todo.setTitle(todoRequest.getTitle());
        todo.setContent(todoRequest.getContent());
        todo.setTimeStart(todoRequest.getTimeStart());
        todo.setTimeEnd(todoRequest.getTimeEnd());

        repo.save(todo);

        return new TodoResponse(todo);
    }



    public String deleteTodo(Long id){
        repo.deleteById(id);
        return "Deleted";

    }
}
