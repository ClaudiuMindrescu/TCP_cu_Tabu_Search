package com.usv.TCP_cu_Tabu_Search;

import java.util.LinkedList;

public class TabuList {
    private LinkedList<Tour> tabuList;
    private int maxSize;

    public TabuList(int maxSize) {
        this.tabuList = new LinkedList<>();
        this.maxSize = maxSize;
    }

    public void add(Tour tour) {
        if (tabuList.size() >= maxSize) {
            tabuList.poll();
        }
        tabuList.add(tour);
    }

    public boolean contains(Tour tour) {
        return tabuList.contains(tour);
    }

}
