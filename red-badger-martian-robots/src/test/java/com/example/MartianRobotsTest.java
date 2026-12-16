package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MartianRobotsTest {

    @Test
    @DisplayName("Returns the expected output for the sample input.")
    void returns_expected_output_for_sample_input() {
        String[] input = {"5 3", "1 1 E", "RFRFRFRF", "3 2 N", "FRRFLLFFRRFLL", "0 3 W", "LLFFFLFLFL"};
        assertArrayEquals(new String[] {"1 1 E", "3 3 N LOST", "2 3 S"}, MartianRobots.solve(input));
    }

    @Test
    @DisplayName("Marks a robot as lost at its last position on the grid.")
    void marks_robot_as_lost_at_last_position() {
        String[] input = {"5 3", "3 3 N", "F"};
        assertArrayEquals(new String[] {"3 3 N LOST"}, MartianRobots.solve(input));
    }

    @Test
    @DisplayName("A scent prevents a second robot falling off at the same point.")
    void scent_prevents_second_robot_from_being_lost() {
        String[] input = {"5 3", "3 3 N", "F", "3 3 N", "FR"};
        assertArrayEquals(new String[] {"3 3 N LOST", "3 3 E"}, MartianRobots.solve(input));
    }

    @Test
    @DisplayName("A scent only blocks moves off the grid, not moves onto the grid.")
    void scent_ignores_only_moves_off_the_grid() {
        String[] input = {"5 3", "3 3 N", "F", "3 3 N", "FRRF"};
        assertArrayEquals(new String[] {"3 3 N LOST", "3 2 S"}, MartianRobots.solve(input));
    }

    @Test
    @DisplayName("Processes multiple robots in order.")
    void processes_multiple_robots_in_order() {
        String[] input = {"5 5", "0 0 N", "FF", "1 1 E", "FF"};
        assertArrayEquals(new String[] {"0 2 N", "3 1 E"}, MartianRobots.solve(input));
    }

    @Test
    @DisplayName("An empty instruction string returns the starting state.")
    void empty_instruction_string_returns_starting_state() {
        String[] input = {"5 3", "1 1 E", ""};
        assertArrayEquals(new String[] {"1 1 E"}, MartianRobots.solve(input));
    }

    @Test
    @DisplayName("Rotating left four times returns to the original orientation.")
    void rotating_left_four_times_returns_original_orientation() {
        String[] input = {"5 3", "1 1 N", "LLLL"};
        assertArrayEquals(new String[] {"1 1 N"}, MartianRobots.solve(input));
    }

    @Test
    @DisplayName("Rotating right four times returns to the original orientation.")
    void rotating_right_four_times_returns_original_orientation() {
        String[] input = {"5 3", "1 1 N", "RRRR"};
        assertArrayEquals(new String[] {"1 1 N"}, MartianRobots.solve(input));
    }

    @Test
    @DisplayName("Rejects coordinates above 50.")
    void rejects_coordinates_above_50() {
        String[] input = {"51 3", "1 1 N", "F"};
        assertThrows(InvalidCoordinateException.class, () -> MartianRobots.solve(input));
    }

    @Test
    @DisplayName("Rejects input without a grid and at least one robot.")
    void rejects_incomplete_input() {
        assertThrows(InvalidInputException.class, () -> MartianRobots.solve(new String[] {"5 3"}));
    }

    @Test
    @DisplayName("Handles a single-cell grid.")
    void handles_single_cell_grid() {
        String[] input = {"0 0", "0 0 N", "F"};
        assertArrayEquals(new String[] {"0 0 N LOST"}, MartianRobots.solve(input));
    }

    @Test
    @DisplayName("Handles the maximum coordinate value of 50 without losing the robot.")
    void handles_large_grid_maximum_coordinate() {
        // Walk a robot from (0,0) to (50,50) on a 50x50 grid.
        StringBuilder instructions = new StringBuilder();
        for (int i = 0; i < 50; i++) {
            instructions.append('F');
        }
        instructions.append('R');
        for (int i = 0; i < 50; i++) {
            instructions.append('F');
        }
        String[] input = {
            "50 50",
            "0 0 N",
            instructions.toString()
        };
        assertArrayEquals(new String[] {"50 50 E"}, MartianRobots.solve(input));
    }
}
