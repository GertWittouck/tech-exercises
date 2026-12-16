package com.example;

public enum Orientation {
    N, W, S, E;

    public Orientation turn(Instruction instruction) {
        return switch (this) {
            case N -> switch (instruction) {
                case L -> Orientation.W;
                case R -> Orientation.E;
                case F -> this;
            };
            case E -> switch (instruction) {
                case L -> Orientation.N;
                case R -> Orientation.S;
                case F -> this;
            };
            case S -> switch (instruction) {
                case L -> Orientation.E;
                case R -> Orientation.W;
                case F -> this;
            };
            case W -> switch (instruction) {
                case L -> Orientation.S;
                case R -> Orientation.N;
                case F -> this;
            };
        };
    }
}
