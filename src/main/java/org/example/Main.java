package org.example;
import org.example.controller.AdventureController;
import org.example.exception.InvalidInputException;
import org.example.model.CharacterBase;
import org.example.model.Quest;
import org.example.model.World;
import org.example.model.Hero;
import org.example.model.Villain;
import org.example.utils.ReflectionUtils;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        AdventureController controller = new AdventureController();

        System.out.println("1CREATING WORLD");
        String uniqueName = "Ooo_" + System.currentTimeMillis();
        World world = controller.createWorld(uniqueName, "Canon");
        System.out.println("Success: " + world.getName());

        System.out.println("\n2CREATING CHARACTERS");
        Hero finn = new Hero(0, "Finn_" + System.currentTimeMillis(), 90, world.getId());
        CharacterBase savedFinn = controller.createCharacter(finn);
        System.out.println("Created Hero: " + savedFinn.getName());

        Villain lich = new Villain(0, "The Lich_" + System.currentTimeMillis(), 100, world.getId());
        CharacterBase savedLich = controller.createCharacter(lich);
        System.out.println("Created Villain: " + savedLich.getName());

        System.out.println("\n3EXCEPTION HANDLING DEMO");
        try {
            System.out.println("Attempting to create weak hero...");
            Hero weakHero = new Hero(0, "WeakGuy", 0, world.getId());
            controller.createCharacter(weakHero);
        } catch (InvalidInputException e) {
            System.out.println("CAUGHT EXCEPTION: " + e.getMessage());
        }

        System.out.println("\n4QUESTS & LOGIC");
        Quest quest = new Quest(0, "Save Princess_" + System.currentTimeMillis(), 95, world);
        controller.createQuest(quest);
        System.out.println("Result 1: " + controller.tryQuest(savedFinn, quest));
        System.out.println("Result 2: " + controller.tryQuest(savedLich, quest));

        System.out.println("\n5REFLECTION");
        ReflectionUtils.inspectClass(quest);

        System.out.println("\n6LAMBDA SORTING");
        List<CharacterBase> list = controller.getAllCharacters();
        list.sort((c1, c2) -> Integer.compare(c2.getPowerLevel(), c1.getPowerLevel()));
        list.forEach(c -> System.out.println(c.getName() + " -> Power: " + c.getPowerLevel()));
    }
}