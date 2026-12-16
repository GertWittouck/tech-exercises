package com.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Moves robots around a rectangular grid on Mars and reports where each one ends up.
 */
public final class MartianRobots {

    private MartianRobots() {
    }

    /**
     * @param input the upper-right coordinate of the grid (e.g. {@code "5 3"}), followed by
     *              pairs of lines per robot: its start position and orientation
     *              (e.g. {@code "1 1 E"}) and its instructions
     *              (e.g. {@code "RFRFRFRF"}).
     * @return one entry per robot with its final position and orientation,
     *         with {@code " LOST"} appended when the robot fell off the grid.
     */
    public static String[] solve(String[] input) {
        if (input == null || input.length < 3) {
            throw new InvalidInputException();
        }

        Coordinate upperRight = parseCoordinate(input[0]);
        Grid grid = new Grid(upperRight);

        List<String> results = new ArrayList<>();

        for (int index = 1; index <= input.length - 1; index += 2) {
            MartianRobotState martianRobotState = MartianRobotState.forInput(input[index]);
            List<Instruction> instructions = parseInstructions(input[index + 1]);

            String gameResult = martianRobotState.toString();
            for (Instruction instruction : instructions) {
                MartianRobotState newState = martianRobotState.move(instruction);
                if (grid.isLost(newState.coordinate())) {
                    if (grid.isSented(martianRobotState.coordinate())) {
                        continue;
                    }
                    grid.addSent(martianRobotState.coordinate());
                    gameResult = martianRobotState + " LOST";
                    break;
                }
                martianRobotState = newState;
                gameResult = martianRobotState.toString();
            }

            results.add(gameResult);
        }

        String[] gameResults = new String[results.size()];
        return results.toArray(gameResults);
    }

    private static Coordinate parseCoordinate(String coordinatesValue) {
        if (coordinatesValue == null) {
            throw new InvalidCoordinateInputException();
        }
        String[] points = coordinatesValue.strip().split(" ");
        if (points.length != 2) {
            throw new InvalidCoordinateInputException(coordinatesValue);
        }
        return new Coordinate(Integer.parseInt(points[0]), Integer.parseInt(points[1]));
    }

    private static List<Instruction> parseInstructions(String input) {
        if (input == null || input.isEmpty()) {
            return List.of();
        }

        String instructionValues = input;
        if (input.length() >= 100) {
            instructionValues = input.strip().substring(0, 101);
        }

        return instructionValues.chars()
            .mapToObj(character -> String.valueOf((char) character))
            .map(Instruction::valueOf)
            .toList();
    }
}
