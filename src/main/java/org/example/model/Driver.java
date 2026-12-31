package org.example.model;

public class Driver {
    private int id;
    private String name;
    private String team;
    private DriverStatus status;
    private int skillLevel;

    protected Driver() {
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTeam() {
        return team;
    }

    public DriverStatus getStatus() {
        return status;
    }

    public int getSkillLevel() {
        return skillLevel;
    }

    @Override
    public String toString() {
        return "[%d] %s (%s) - %s, skillLevel=%d".formatted(id, name, team, status, skillLevel);
    }
}
