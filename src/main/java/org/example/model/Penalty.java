package org.example.model;

public class Penalty {
    private int id;
    private int fahrerId;
    private SafeGrund grund;
    private int seconds;
    private int lap;

    protected Penalty() {
    }

    public int getId() {
        return id;
    }

    public int getFahrerId() {
        return fahrerId;
    }

    public SafeGrund getGrund() {
        return grund;
    }

    public int getSeconds() {
        return seconds;
    }

    public int getLap() {
        return lap;
    }
}
