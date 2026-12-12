package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point point) {
        points.add(point);
    }

    private ArrayList<Double> getSides() {
        ArrayList<Double> sides = new ArrayList<>();
        int n = points.size();
        if (n < 2) {
            return sides;
        }
        for (int i = 0; i < n; i++) {
            Point from = points.get(i);
            Point to = points.get((i + 1) % n);
            sides.add(from.distance(to));
        }
        return sides;
    }
    public double calculatePerimeter() {
        double sum = 0;
        for (double side : getSides()) {
            sum += side;
        }
        return sum;
    }
    public double getAverageSide() {
        ArrayList<Double> sides = getSides();
        if (sides.isEmpty()) {
            return 0;
        }
        return calculatePerimeter() / sides.size();
    }
    public double getLongestSide() {
        double longest = 0;
        for (double side : getSides()) {
            if (side > longest) {
                longest = side;
            }
        }
        return longest;
    }
}
