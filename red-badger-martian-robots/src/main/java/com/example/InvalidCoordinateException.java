package com.example;

public class InvalidCoordinateException extends RuntimeException {

    public InvalidCoordinateException(int x, int y) {
        super("Coordinate (" + x + ", " + y + ") exceeds the maximum value of 50");
    }
}
