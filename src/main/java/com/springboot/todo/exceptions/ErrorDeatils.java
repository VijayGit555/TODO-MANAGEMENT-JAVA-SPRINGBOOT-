package com.springboot.todo.exceptions;

import java.time.LocalDateTime;

public record ErrorDeatils(LocalDateTime time, String path, String message) {
}
