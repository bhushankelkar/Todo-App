package com.todoapp.todo.exception;

public class UnprocessableException extends Exception{
    public UnprocessableException(){
        super("Unprocessable Entity");
    }
}
