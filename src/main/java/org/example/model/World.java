package org.example.model;
public class World extends BaseEntity {
    private String universeType;
    public World(int id, String name, String universeType) {
        super(id, name);
        this.universeType = universeType;
    }
    @Override
    public String getRole() { return "WORLD"; }
    public String getUniverseType() { return universeType; }
}
