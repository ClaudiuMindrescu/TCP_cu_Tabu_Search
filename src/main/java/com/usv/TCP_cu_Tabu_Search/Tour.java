package com.usv.TCP_cu_Tabu_Search;

import java.util.ArrayList;
import java.util.Collections;

public class Tour {
    ArrayList<City> tour;
    private double distance = 0;

    public Tour(ArrayList<City> tour) {
        this.tour = new ArrayList<>(tour);
    }

    public double getDistance() {
        if (distance == 0) {
            double tourDistance = 0;
            for (int i = 0; i < tour.size(); i++) {
                City fromCity = tour.get(i);
                City destinationCity = tour.get((i + 1) % tour.size());
                tourDistance += fromCity.distanceTo(destinationCity);
            }
            distance = tourDistance;
        }
        return distance;
    }

    public void generateIndividual() {
        Collections.shuffle(tour);
    }
}
