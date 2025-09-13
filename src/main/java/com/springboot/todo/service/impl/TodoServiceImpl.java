package com.springboot.todo.service.impl;

import com.springboot.todo.dto.TodoDto;
import com.springboot.todo.entity.Todo;
import com.springboot.todo.exceptions.ResourceNotFoundException;
import com.springboot.todo.repository.TodoRepository;
import com.springboot.todo.service.TodoService;
import com.springboot.todo.utils.MapStruct;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
//@NoArgsConstructor
public class TodoServiceImpl implements TodoService {

    private TodoRepository todoRepository;

    public TodoDto addTodo(TodoDto todoDto) throws Exception {
        if(getTodo(todoDto.getId())!=null){
            throw new Exception("already TODO found with incoming ID");
        }
        return MapStruct.MAPPER.mapTodoDto(todoRepository
                .save(MapStruct.MAPPER.mapTodo(todoDto)));
    }

    @Override
    public List<TodoDto> allTodos() {
        return todoRepository.findAll().stream()
                .map(MapStruct.MAPPER::mapTodoDto)
                .collect(Collectors.toList());
    }

    @Override
    public TodoDto getTodo(Long id) {
//        Optional<Todo> byIdTodo = todoRepository.findById(id);
//        return byIdTodo.isPresent() ? MapStruct.MAPPER.mapTodoDto(byIdTodo.get())
//                : new TodoDto();
        return MapStruct.MAPPER.mapTodoDto(todoRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Todo Not Found for id : "+id)));
    }

    @Override
    public TodoDto updateTodo(TodoDto todoDto) throws Exception{
        boolean isTodoAvailableToUpdate = todoRepository.findById(todoDto.getId()).isPresent();
        if(!isTodoAvailableToUpdate) throw new Exception("No Todo Available with Id = "+todoDto.getId()+" to Update");
        return MapStruct.MAPPER.mapTodoDto(todoRepository.
                save(MapStruct.MAPPER.mapTodo(todoDto)));
    }

    @Override
    public void deleteTodo(Long id) {
        todoRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("No Todo found to delete with ID "+id));
        todoRepository.deleteById(id);
    }

    @Override
    public TodoDto completeTodo(Long id) {
        Todo todo = todoRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("No Todo found to complete with ID "+id));
        todo.setCompleted(true);
        todoRepository.save(todo);
        return MapStruct.MAPPER.mapTodoDto(todo);
    }

    @Override
    public TodoDto inCompleteTodo(Long id) {
        Todo todo = todoRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("No Todo found to perform in-complete with entered ID = "+id));
        todo.setCompleted(false);
        todoRepository.save(todo);
        return MapStruct.MAPPER.mapTodoDto(todo);
    }

}
