package org.example.model;

public class Event {
    private int id;
    private int entityId;
    private EventType type;
    private int points;
    private int day;

    protected Event() {
    }

    public int getId() {
        return id;
    }

    public int getEntityId() {
        return entityId;
    }

    public EventType getType() {
        return type;
    }

    public int getPoints() {
        return points;
    }

    public int getDay() {
        return day;
    }
}
