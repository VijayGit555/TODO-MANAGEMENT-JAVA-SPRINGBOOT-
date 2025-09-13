package com.springboot.todo.dto;

import jakarta.persistence.Column;
import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class TodoDto {

    private Long id;
    private String title;
    private String description;
    private boolean completed;
}
