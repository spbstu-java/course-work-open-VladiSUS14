package com.suslikov.labs_fx.features.lab1;

public class FlyStrategy implements MoveStrategy {
    @Override
    public void move(String from, String to) {
        System.out.println("Flying from " + from + " to " + to);
    }

    @Override
    public String getDescription() {
        return "Flying";
    }
}