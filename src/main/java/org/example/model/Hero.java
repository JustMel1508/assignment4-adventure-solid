package org.example.model;
public class Hero extends CharacterBase {
    public Hero(int id, String name, int powerLevel, int worldId) {
        super(id, name, powerLevel, worldId, "HERO");
    }
    @Override
    public String getRole() { return "HERO"; }
}