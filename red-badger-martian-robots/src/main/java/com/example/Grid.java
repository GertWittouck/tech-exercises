package com.example;

import java.util.ArrayList;
import java.util.List;

public class Grid {

    private final Coordinate lowerLeft;
    private final Coordinate upperRight;
    private final List<Coordinate> sentedCoordinates = new ArrayList<>();

    public Grid(Coordinate upperRight) {
        this.lowerLeft = new Coordinate(0, 0);
        this.upperRight = upperRight;
    }

    public Coordinate lowerLeft() {
        return lowerLeft;
    }

    public Coordinate upperRight() {
        return upperRight;
    }

    public void addSent(Coordinate coordinate) {
        if (!sentedCoordinates.contains(coordinate)) {
            sentedCoordinates.add(coordinate);
        }
    }

    public boolean isSented(Coordinate coordinate) {
        return sentedCoordinates.contains(coordinate);
    }

    public boolean isLost(Coordinate robotCoordinate) {
        if (robotCoordinate.x() < lowerLeft().x()) {
            return true;
        }
        if (robotCoordinate.y() < lowerLeft().y()) {
            return true;
        }
        if (robotCoordinate.x() > upperRight().x()) {
            return true;
        }
        if (robotCoordinate.y() > upperRight().y()) {
            return true;
        }
        return false;
    }
}
