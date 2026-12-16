package com.example;

public class InvalidInputException extends RuntimeException {

    public InvalidInputException() {
        super("Invalid input");
    }
}
