package com.task_manager.task_manager.ExceptionHandling;

public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(String message) {
        super(message);
    }
}