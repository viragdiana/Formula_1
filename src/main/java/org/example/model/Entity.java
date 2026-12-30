package org.example.model;

public class Entity {
    private int id;
    private String name;
    private String category;
    private EntityStatus status;
    private int level;

    protected Entity() {
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public EntityStatus getStatus() {
        return status;
    }

    public int getLevel() {
        return level;
    }

    @Override
    public String toString() {
        return "[%d] %s (%s) - %s, level=%d".formatted(id, name, category, status, level);
    }
}
