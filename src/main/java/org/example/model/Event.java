package org.example.model;

public class Event {
    private int id;
    private int fahrerId;
    private EventType typ;
    private int basePoints;
    private int lap;

    protected Event() {
    }

    public int getId() {
        return id;
    }

    public int getFahrerId() {
        return fahrerId;
    }

    public EventType getTyp() {
        return typ;
    }

    public int getBasePoints() {
        return basePoints;
    }

    public int getLap() {
        return lap;
    }
}
