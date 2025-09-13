package com.springboot.todo.utils;

import com.springboot.todo.dto.TodoDto;
import com.springboot.todo.entity.Todo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface MapStruct {

    MapStruct MAPPER = Mappers.getMapper(MapStruct.class);

    Todo mapTodo(TodoDto todoDto);

    TodoDto mapTodoDto(Todo todo);
}
