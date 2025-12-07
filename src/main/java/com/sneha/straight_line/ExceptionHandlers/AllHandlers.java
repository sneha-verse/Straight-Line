package com.sneha.straight_line.ExceptionHandlers;


import com.sneha.straight_line.exceptions.ExpenseNotFoundException;
import com.sneha.straight_line.exceptions.TaskNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AllHandlers {

    @ExceptionHandler(TaskNotFoundException.class)
    private ResponseEntity<String> handleTaskNotFoundException (TaskNotFoundException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @ExceptionHandler(ExpenseNotFoundException.class)
    private ResponseEntity<String> handleExpenseNotFoundException(ExpenseNotFoundException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
