package com.usv.TCP_cu_Tabu_Search;

public class City {
    private double x;
    private double y;

    public City(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distanceTo(City city) {
        double xDistance = Math.abs(this.x - city.x);
        double yDistance = Math.abs(this.y - city.y);
        return Math.sqrt((xDistance * xDistance) + (yDistance * yDistance));
    }

    @Override
    public String toString() {
        return String.format("City{x=%.2f, y=%.2f}", x, y);
    }
}
