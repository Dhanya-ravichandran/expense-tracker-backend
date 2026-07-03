package com.expensetracker.exception;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseBody
    public Map<String, String> handleValidationException(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }

        return errors;
    }

    // Expense not found
    @ExceptionHandler(ExpenseNotFoundException.class)
    @ResponseBody
    public String handleExpenseNotFound(ExpenseNotFoundException ex) {
        return ex.getMessage();
    }

    // User not found
    @ExceptionHandler(UserNotFoundException.class)
    @ResponseBody
    public String handleUserNotFound(UserNotFoundException ex) {
        return ex.getMessage();
    }

    // All other exceptions
    @ExceptionHandler(Exception.class)
    @ResponseBody
    public String handleGeneralException(Exception ex) {
        return "Error : " + ex.getMessage();
    }
}