package com.springboot.todo.controller;

import com.springboot.todo.dto.TodoDto;
import com.springboot.todo.service.TodoService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
//@NoArgsConstructor
@RequestMapping("api/todos")
public class TodoController {

    private TodoService service;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TodoDto> addTodo(@RequestBody TodoDto todoDto) throws Exception {
        System.out.println("inside addTodo");
        TodoDto save = service.addTodo(todoDto);
        return save!=null ? new ResponseEntity<>(save, HttpStatus.CREATED)
                : new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<List<TodoDto>> allTods(){
        return new ResponseEntity<>(service.allTodos(),HttpStatus.FOUND);
    }

    @GetMapping("{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<TodoDto> getTodo(@PathVariable Long id){
        return new ResponseEntity<>(service.getTodo(id),HttpStatus.FOUND);
    }

    @PutMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TodoDto> updateTodo(@RequestBody TodoDto todoDto) throws Exception {
        TodoDto updatedTodo = service.updateTodo(todoDto);
        return  updatedTodo!= null ? new ResponseEntity<>(updatedTodo,HttpStatus.OK)
                :new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteTaodo(@PathVariable Long id){
        service.deleteTodo(id);
        return "todo delete successFull";
    }

    @PatchMapping("complete/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<TodoDto> completeTodo(@PathVariable Long id){
        return new ResponseEntity<>(service.completeTodo(id),HttpStatus.OK);
    }

    @PatchMapping("incomplete/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<TodoDto> inCompleteTodo(@PathVariable Long id){
        return new ResponseEntity<>(service.inCompleteTodo(id),HttpStatus.OK);
    }
}
