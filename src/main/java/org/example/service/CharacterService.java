package org.example.service;
import org.example.model.CharacterBase;
import org.example.repository.impl.CharacterRepository;
import java.util.List;
public class CharacterService {
    private final CharacterRepository repository = new CharacterRepository();
    public CharacterBase createCharacter(CharacterBase character) {
        character.check();
        return repository.create(character);
    }
    public List<CharacterBase> getAllCharacters() {
        return repository.getAll();
    }
}