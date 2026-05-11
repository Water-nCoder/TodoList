package com.project.theMostS1mpleTodoList.Service;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter

public class TodoRequest {
    private String title;
    private String content;
    private LocalDateTime timeEnd;
    private LocalDateTime timeStart;
}
