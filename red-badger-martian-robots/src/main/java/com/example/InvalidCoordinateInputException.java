package com.example;

public class InvalidCoordinateInputException extends RuntimeException {

    public InvalidCoordinateInputException() {
        super("Missing coordinate input");
    }

    public InvalidCoordinateInputException(String input) {
        super("Invalid coordinate input: '" + input + "'");
    }
}
