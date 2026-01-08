package com.usv.TCP_cu_Tabu_Search;

import java.util.ArrayList;
import java.util.Collections;

public class TabuSearch {
    private ArrayList<City> initialCities;
    private TabuList tabuList;
    private Tour bestTour;
    private int maxIterations;

    public TabuSearch(ArrayList<City> cities, int maxIterations, int tabuListSize) {
        this.initialCities = new ArrayList<>(cities);
        this.tabuList = new TabuList(tabuListSize);
        this.bestTour = new Tour(new ArrayList<>(cities));
        this.maxIterations = maxIterations;
        this.bestTour.generateIndividual();
    }

    public void search() {
        Tour currentTour = new Tour(new ArrayList<>(initialCities));
        currentTour.generateIndividual();

        for (int i = 0; i < maxIterations; i++) {
            ArrayList<Tour> neighbors = generateNeighbors(currentTour);
            Tour bestNeighbor = null;

            for (Tour neighbor : neighbors) {
                if (!tabuList.contains(neighbor) && (bestNeighbor == null || neighbor.getDistance() < bestNeighbor.getDistance())) {
                    bestNeighbor = neighbor;
                }
            }

            if (bestNeighbor.getDistance() < bestTour.getDistance()) {
                bestTour = new Tour(new ArrayList<>(bestNeighbor.tour));
            }
            tabuList.add(currentTour);
            currentTour = new Tour(new ArrayList<>(bestNeighbor.tour));
        }
    }

    private ArrayList<Tour> generateNeighbors(Tour currentTour) {
        ArrayList<Tour> neighbors = new ArrayList<>();
        for (int i = 0; i < currentTour.tour.size(); i++) {
            for (int j = i + 1; j < currentTour.tour.size(); j++) {
                Tour newTour = new Tour(new ArrayList<>(currentTour.tour));
                Collections.swap(newTour.tour, i, j);
                neighbors.add(newTour);
            }
        }
        return neighbors;
    }

    public Tour getBestTour() {
        return bestTour;
    }
}

