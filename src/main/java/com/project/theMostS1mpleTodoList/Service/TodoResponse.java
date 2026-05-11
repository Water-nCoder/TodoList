package com.project.theMostS1mpleTodoList.Service;

import com.project.theMostS1mpleTodoList.Models.Todo;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class TodoResponse {
    private String title;
    private String content;
    private LocalDateTime timeEnd;
    private LocalDateTime timeStart;

    public TodoResponse(Todo todo) {
        this.title=todo.getTitle();
        this.timeStart = todo.getTimeStart();
        this.timeEnd = todo.getTimeEnd();
        this.content = todo.getContent();
    }
}
