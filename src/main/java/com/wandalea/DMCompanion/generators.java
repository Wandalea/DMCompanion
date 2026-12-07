package com.wandalea.DMCompanion;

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
            case "spell": return RandGenSpell();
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
              break;
            case "Rare" :
            case "Very Rare":
               tier = 2;
               break;
            case "Legendary":
                tier = 3;
                break;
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


    private Map<String, Object> RandGenSpell() {
        String level = weightedPick(
            new String[]{"Cantrip", "Level 1", "Level 2", "Level 3", "Level 4", "Level 5", "Level 6", "Level 7", "Level 8", "Level 9"},
            new int[]{25, 20, 15, 12, 10, 7, 5, 3, 2, 1 });
        String type = pick(List.of("Abjuration", "Conjuration", "Divination", "Enchantment","Illusion", "Necromancy","Evocation", "Transmutation"));
        String prefix = pick(List.of("Gleaming", "Runed", "Whispering", "Sacred", "Ancient", "Astral", "Cursed", "Wandering", "Ruined", "Shattered", "Dark", "Light", "Frozen", "Etherial", "Forbidden", "Phantom"));
        String base = type.equals("Abjuration") ? pick(List.of("Protection", "Ward", "Barrier", "Dispell", "Banishment", "Aegis"))
            : type.equals("Conjuration") ? pick(List.of("Summon", "Create", "Destruction", "Conjuration", "Spirit", "Guardian", "Portal", "Beast", "Lament"))
            : type.equals("Divination") ? pick(List.of("Scrying", "Vision", "Insight", "Future", "Past"))
            : type.equals("Enchantment") ? pick(List.of("Charm", "Fear", "Command", "Force"))
            : type.equals("Illusion")  ? pick(List.of("Image", "Illusion", "Mirage","Veil"))
            : type.equals("Necromancy") ? pick(List.of("Decay", "Curse", "Drain", "Touch"))
            : type.equals("Evocation") ? pick(List.of("Blast", "Bolt", "Burst", "Strike"))
            : pick(List.of("Shift", "Alteration", "Transfomation"));

        String DamageType = pick(List.of("Cold", "Psychic", "Fire", "Poison", "Lighning", "Radiant", "Necrotic", "Thunder", "Acid"));
        String flavor = pick(List.of(
            "This spell finds you in the form of an old friend",
            "A scroll appears in your hands gifting you its power",
            "The old spellbook shudders in your grasp before it disentegrates leaving you with only one page.",
            "It seems you are being watched over by a benvolent spirit, they gave you a spell.",
            "After hours in the library you have mastered a new spell.",
            "It seems that the last potionyou drank had an unknown side effect, you gained a spell"
        ));

        Map<String, Object> spell = new HashMap<>();
        spell.put("name", prefix + " " + base);
        spell.put("rarity", level);
        spell.put("type", type);
        spell.put("Damage Type", DamageType);
        spell.put("flavor", flavor);
        return spell;
    }
}