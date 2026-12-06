package com.DMCompanion.demo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class generators{

    private static final Random RANDOM = new Random();

    private static String pick(List<String> list) {
        return list.get(RANDOM.nextInt(list.size()));
    }

    private static String weightedPick(String[] values, int[] weights) {
        int total = 0;
        for (int w : weights) total += w;
        int cursor = 0;
        int roll = RANDOM.nextInt(total);
        for (int i = 0; i < weights.length; i++) {
            cursor += weights[i];
            if (roll < cursor) return values[i];
        }
        return values[values.length - 1];
    }

    @GetMapping("/api/generate/{type}")
    public Map<String, Object> generate(@PathVariable String type) {
        switch (type.toLowerCase()) {
            case "item": return genItem();
            default:
                Map<String, Object> err = new HashMap<>();
                err.put("error", "unknown type: " + type);
                return err;
        }
    }

    private Map<String, Object> genItem() {
        String rarity = weightedPick(
            new String[]{"Common", "Uncommon", "Rare", "Very Rare", "Legendary"},
            new int[]{45, 25, 18, 8, 4});
        String type = pick(List.of("Weapon", "Armor", "Charm", "Relic","Item", "Potion"));
        String prefix = pick(List.of("Gleaming", "Runed", "Whispering", "Sacred", "Ember", "Astral", "Cursed", "Wandering", "Ruined", "Shattered", "Dark", "Light", "Frozen", "Aether", "Ashen"));
        String base = type.equals("Weapon") ? pick(List.of("Sword", "Dagger", "Staff", "Axe", "Short Bow", "Long Sword", "Long Bow", "Dart", "Club", "Flail"))
            : type.equals("Armor") ? pick(List.of("Plate", "Hide", "Robe", "Shield", "Padded", "Leather", "Studded Leather", "Chain Shirt", "Breastplate", "Chain mail", "Ring mail"))
            : type.equals("Charm") ? pick(List.of("Amulet", "Sigil", "Talisman"))
            : type.equals("Relic") ? pick(List.of("Chalice", "Idol", "Effigy"))
            : type.equals("Item")  ? pick(List.of("Crown", "Circlet", "Ring","Cloak", "Bag"))
            : pick(List.of("Elixir", "Draught", "Potion"));
        int tier;
        switch (rarity) {  
            case "Common": 
            case "Uncommon":
              tier = 1;
            case "Rare" :
            case "Very Rare":
               tier = 2;  
            case "Legendary":
                tier = 3; 
            default:
              tier = 1;
        };
        String bonus = "+" + tier + " " + pick(List.of("to attack", "to AC", "to spell save", "to dexterity", "to speed"));
        String flavor = pick(List.of(
            "Its edge hums with a memory long forgotten.",
            "A warmth lingers inside, patient as a hearth.",
            "The maker's mark is scratched into the grip.",
            "It hums faintly when the moon is full.",
            "The metal feels hammered by ghosts."
        ));

        Map<String, Object> item = new HashMap<>();
        item.put("name", prefix + " " + base);
        item.put("rarity", rarity);
        item.put("type", type);
        item.put("stat", bonus);
        item.put("flavor", flavor);
        return item;
    }
}