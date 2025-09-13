package com.springboot.todo.service;

import com.springboot.todo.dto.TodoDto;
import com.springboot.todo.entity.Todo;
import com.springboot.todo.repository.TodoRepository;

import java.util.List;

public interface TodoService {

    TodoDto addTodo(TodoDto todoDto) throws Exception;

    List<TodoDto> allTodos();

    TodoDto getTodo(Long id);

    TodoDto updateTodo(TodoDto todoDto) throws Exception;

    void deleteTodo(Long id);

    TodoDto completeTodo(Long id);

    TodoDto inCompleteTodo(Long id);
}
