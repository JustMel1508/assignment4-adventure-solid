package org.example.service;
import org.example.exception.InvalidInputException;
import org.example.model.World;
import org.example.repository.impl.WorldRepository;
import java.util.List;
public class WorldService {
    private final WorldRepository repository = new WorldRepository();
    public World createWorld(String name, String type) {
        if (name == null || name.isEmpty()) {
            throw new InvalidInputException("World name empty");
        }
        return repository.create(new World(0, name, type));
    }
    public List<World> getAllWorlds() {
        return repository.getAll();
    }
}