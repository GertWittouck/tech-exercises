package com.example;

public record Coordinate(int x, int y) {

    public Coordinate {
        if (x > 50 || y > 50) {
            throw new InvalidCoordinateException(x, y);
        }
    }

    public Coordinate move(Orientation orientation, Instruction instruction) {
        return switch (instruction) {
            case L, R -> this;
            case F -> switch (orientation) {
                case N -> new Coordinate(this.x(), this.y() + 1);
                case E -> new Coordinate(this.x() + 1, this.y());
                case S -> new Coordinate(this.x(), this.y() - 1);
                case W -> new Coordinate(this.x() - 1, this.y());
            };
        };
    }
}
