package com.suslikov.labs_fx.features.lab1;

public class TeleportStrategy implements MoveStrategy {
    @Override
    public void move(String from, String to) {
        System.out.println("Teleporting from " + from + " to " + to);
    }

    @Override
    public String getDescription() {
        return "Teleport";
    }
}