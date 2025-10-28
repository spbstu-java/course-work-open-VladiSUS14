package com.suslikov.labs_fx.features.lab1;

public class HorseStrategy implements MoveStrategy {
    @Override
    public void move(String from, String to) {
        System.out.println("Riding horse from " + from + " to " + to);
    }

    @Override
    public String getDescription() {
        return "Horse";
    }
}