package org.example.model;
public class Quest {
    private int id;
    private String title;
    private int requiredPower;
    private World world;
    public Quest(int id, String title, int requiredPower, World world) {
        this.id = id;
        this.title = title;
        this.requiredPower = requiredPower;
        this.world = world;
    }
    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getRequiredPower() { return requiredPower; }
    public World getWorld() { return world; }
    @Override
    public String toString() {
        return "Quest: " + title + " (Requires Power: " + requiredPower + ")";
    }
}