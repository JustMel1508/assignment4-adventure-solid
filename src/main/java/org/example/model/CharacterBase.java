package org.example.model;
import org.example.interfaces.Validatable;
import org.example.exception.InvalidInputException;
public abstract class CharacterBase extends BaseEntity implements Validatable {
    protected int powerLevel;
    protected int worldId;
    protected String type;
    public CharacterBase(int id, String name, int powerLevel, int worldId, String type) {
        super(id, name);
        this.powerLevel = powerLevel;
        this.worldId = worldId;
        this.type = type;
    }
    @Override
    public void validate() {
        if (powerLevel <= 0) throw new InvalidInputException("Power must be positive");
        if (name == null || name.isEmpty()) throw new InvalidInputException("Name is empty");
    }
    public int getPowerLevel() { return powerLevel; }
    public int getWorldId() { return worldId; }
    public String getType() { return type; }
}