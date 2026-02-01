package org.example.controller;

import org.example.model.CharacterBase;
import org.example.model.Quest;
import org.example.model.World;
import org.example.service.CharacterService;
import org.example.service.QuestService;
import org.example.service.WorldService;
import java.util.List;
public class AdventureController {
    private final WorldService worldService = new WorldService();
    private final CharacterService charService = new CharacterService();
    private final QuestService questService = new QuestService();
    public World createWorld(String name, String type) {
        return worldService.createWorld(name, type);
    }
    public CharacterBase createCharacter(CharacterBase character) {
        return charService.createCharacter(character);
    }
    public List<CharacterBase> getAllCharacters() {
        return charService.getAllCharacters();
    }
    public void createQuest(Quest quest) {
        questService.createQuest(quest);
    }
    public String tryQuest(CharacterBase character, Quest quest) {
        return questService.attemptQuest(character, quest);
    }
}