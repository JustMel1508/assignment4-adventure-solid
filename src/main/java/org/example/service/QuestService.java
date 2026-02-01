package org.example.service;
import org.example.model.CharacterBase;
import org.example.model.Quest;
import org.example.repository.impl.QuestRepository;
public class QuestService {
    private final QuestRepository questRepository = new QuestRepository();
    public Quest createQuest(Quest quest) {
        return questRepository.create(quest);
    }
    public String attemptQuest(CharacterBase character, Quest quest) {
        if (character.getPowerLevel() >= quest.getRequiredPower()) {
            return "SUCCESS: " + character.getName() + " completed " + quest.getTitle();
        }
        return "FAILURE: " + character.getName() + " failed " + quest.getTitle();
    }
}