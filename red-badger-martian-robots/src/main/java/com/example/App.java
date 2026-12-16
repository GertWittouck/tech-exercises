package com.example;

public class App {

    public static void main(String[] args) {
        String[] input = {"5 3", "1 1 E", "RFRFRFRF", "3 2 N", "FRRFLLFFRRFLL", "0 3 W", "LLFFFLFLFL"};
        for (String line : MartianRobots.solve(input)) {
            System.out.println(line);
        }
    }
}
