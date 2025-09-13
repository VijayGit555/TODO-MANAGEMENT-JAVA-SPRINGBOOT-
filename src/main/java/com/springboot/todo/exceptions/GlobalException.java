package com.springboot.todo.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalException extends ResponseEntityExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDeatils> allExceptions(Exception e, WebRequest req){
        System.out.println(e.getMessage());
        return new ResponseEntity<>(new ErrorDeatils(LocalDateTime.now(),
                req.getDescription(false),e.getMessage()), HttpStatus.NOT_FOUND);
    }

}
