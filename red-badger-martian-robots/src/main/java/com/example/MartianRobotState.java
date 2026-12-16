package com.example;

public record MartianRobotState(
    Coordinate coordinate,
    Orientation orientation) {

    public static MartianRobotState forInput(String input) {
        if (input == null) {
            throw new InvalidInputException();
        }
        String[] stateInput = input.split(" ");
        if (stateInput.length != 3) {
            throw new InvalidInputException();
        }
        return new MartianRobotState(
            new Coordinate(Integer.parseInt(stateInput[0]), Integer.parseInt(stateInput[1])),
            Orientation.valueOf(stateInput[2]));
    }

    public MartianRobotState move(Instruction instruction) {
        Orientation orientation = orientation().turn(instruction);
        Coordinate coordinate = coordinate().move(orientation, instruction);

        return new MartianRobotState(coordinate, orientation);
    }

    @Override
    public String toString() {
        return coordinate().x() + " " + coordinate().y() + " " + orientation();
    }
}
