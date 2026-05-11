package com.project.theMostS1mpleTodoList.Repository;

import com.project.theMostS1mpleTodoList.Models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Repo extends JpaRepository<Todo, Long> {
}