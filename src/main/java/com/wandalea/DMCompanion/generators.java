package com.wandalea.DMCompanion;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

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
            case "enemy": return genEnemy();
            case "equipment": return genEquipment();
            case "species-name": return nameGen();
            case "npc": return genNpc();
            case "character" : return genCharacter();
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

        String DamageType = pick(List.of("🧊 Cold 🧊", "🔮 Psychic 🔮", "🔥 Fire 🔥", "🐍 Poison 🐍", "⚡ Lightning ⚡", "☀️ Radiant ☀️", "⚰️ Necrotic ⚰️", "🌩 Thunder 🌩", "🧪 Acid 🧪"));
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

    private Map<String, Object> genEnemy() {
        String cr = weightedPick(
            new String[]{"0", "1/4", "1/2", "1", "3", "5", "10"},
            new int[]{30, 25, 15, 15, 8, 5, 2});
        String type = pick(List.of(
            "Aberration", "Beast", "Celestial", "Construct",
            "Dragon", "Elemental", "Fey", "Fiend", "Giant", "Humanoid", "Monstrosity", "Ooze", "Plant", "Undead"
        ));
         String base = type.equals("Aberration") ? pick(List.of("Mind flayer", "Aboleth", "Flumph", "Beholder", "Cloaker", "Spectator"))
            : type.equals("Beast") ? pick(List.of("Ankylosaurus", "Abyssal Drake", "Bluespawn stormlizard", "Bone-moth", "Dire lion", "Dire shark", "Doomspinner spider", "Dire wolf", "Fey panther"))
            : type.equals("Celestial") ? pick(List.of("Ki-rin", "Deva", "Couatl", "Hollyphant", "Aurumach"))
            : type.equals("Construct") ? pick(List.of("Golem", "Tomb tapper", "Helmed horror", "Animated armor"))
            : type.equals("Dragon")  ? pick(List.of("Amethyst dragon", "Black dragon", "White dragon","Blue dragon"))
            : type.equals("Elemental") ? pick(List.of("Dao", "Djinni", "Efreeti", "Phoenix"))
            : type.equals("Fey") ? pick(List.of("Dryad", "Redcap", "Blink dog", "Boggle"))
            : type.equals("Fiend") ? pick(List.of("Chain devil", "Balor", "Cambion", "Abyssal chicken"))
            : type.equals("Giant") ? pick(List.of("Troll", "Cloud giant", "Storm giant", "Ogre"))
            : type.equals("Humanoid") ? pick(List.of("Drow", "Tiefling", "Elf", "Changeling"))
            : type.equals("Monstrosity") ? pick(List.of("Displacer beast", "Tressym", "Naga", "Abominable yeti"))
            : type.equals("Ooze") ? pick(List.of("Oblex", "Black pudding", "Grey ooze", "Slithering tracker"))
            : type.equals("Plant") ? pick(List.of("Kelpie", "Wood woad", "Blight", "Assassin vine"))
            : pick(List.of("Nightwalker", "Litch", "Vampire", "Alhoon"));
        int hp = RANDOM.nextInt(250);
        String weapon = pick(List.of("Claw", "Bite", "Slash", "Stab", "Magic", "Force"));
        String attack = "+" + (RANDOM.nextInt(5) + 2) + " " + weapon;
        int ac = 12 + RANDOM.nextInt(8);
        int xp;
        switch (cr) {
            case "0":
              xp = 50;
              break;
            case "1/4" :
                xp = 100;
                break;
            case "1/2":
               xp = 200;
               break;
            case "1":
                xp = 300;
                break;
            case "3":
                xp = 700;
                break;
            case "5":
                xp = 1000;
                break;
            case "10":
                xp = 2000;
                break;
            default:
              xp = 100;
        };
        String flavor = pick(List.of(
            "As you traverse the old side road you are ambushed",
            "The light of the fire dims and as you settle to rest for the night you hear a rustle in the trees",
            "You enter the shop only to feel a chill run down your spine and hear a loud thump in the next room",
            "Your current quest leads you into battle"
        ));

        Map<String, Object> enemy = new HashMap<>();
        enemy.put("name", base);
        enemy.put("type", "Enemy");
        enemy.put("cr", cr);
        enemy.put("hp", hp);
        enemy.put("attack", attack);
        enemy.put("ac", ac);
        enemy.put("xp", xp);
        enemy.put("flavor", flavor);
        return enemy;
};


private Map<String, Object> genEquipment() {
         String rarity = weightedPick(
            new String[]{"Common", "Uncommon", "Rare", "Legendary"},
            new int[]{50, 30, 14, 6}
        );
        String type = pick(List.of("Weapon", "Armor", "Shield", "Adventuring gear", "Tool", "Ammunition"));
        String base = type.equals("Weapon") ? pick(List.of("Sword", "Long sword", "Bow", "Dagger", "Rapier", "Flail", "Axe", "Quarterstaff", "Sickle"))
            : type.equals("Armor") ? pick(List.of("Chain mail", "Ring mail", "Leather", "Plate", "Leather", "Breastplate", "Scale mail", "Hide", "Padded"))
            : type.equals("Shield") ? pick(List.of("Shield", "Sentinel Shield", "Animated Shield", "Spellguard Shield"))
            : type.equals("Adventuring gear") ? pick(List.of("Alchemist's fire", "", "Antigravity belt", "Antitoxin"))
            : type.equals("Tool")  ? pick(List.of("Analysis tools", "Alchemist's supplies", "Disguise kit","Herbalism kit"))
            : pick(List.of("Needles", "Bolts", "Energy cells", "Arrows"));
        String name = base;
        String attack = "";
        String ac = "";
        int cost;
        if (type.equals("Weapon")) {
            name = pick(List.of("Sword", "Long sword", "Bow", "Dagger", "Rapier", "Flail", "Axe", "Quarterstaff", "Sickle"));
            switch (name) {
                case "Sword":
                    attack = RANDOM.nextInt(3) +"d8"+" slashing";
                    break;
                case "Long sword":
                    attack = RANDOM.nextInt(3) +"d12"+" slashing";
                    break;
                case "Bow":
                    attack = RANDOM.nextInt(3) +"d10"+" piercing";
                    break;
                case "Dagger":
                    attack = RANDOM.nextInt(3) +"d6"+ " +" + RANDOM.nextInt(4) +" slashing";
                    break;
                case "Rapier":
                    attack = RANDOM.nextInt(3) +"d6"+" piercing";
                    break;
                case "Flail":
                    attack = RANDOM.nextInt(3) +"d10"+" bludgeoning";
                    break;
                case "Axe":
                    attack = RANDOM.nextInt(3) +"d12"+" slashing";
                    break;
                case "Quarterstaff":
                    attack = RANDOM.nextInt(3) +"d8 + 2d4"+" piercing";
                    break;
                case "Sickle":
                    attack = RANDOM.nextInt(3) +"d12 slashing";
                    break;
                default:
                    attack = "1d6 piercing";
            }
            ac = "";
            cost = RANDOM.nextInt(1500);
        } else if (type.equals("Armor")) {
            name = pick(List.of("Chain mail", "Ring mail", "Leather", "Plate", "Breastplate", "Scale mail", "Hide", "Padded"));
            switch (name) {
                case "Chain mail":
                case "Ring mail":
                case "Leather":
                case "Plate":
                case "Breastplate":
                case "Scale mail":
                case "Hide":
                case "Padded":
                    ac = "+" + RANDOM.nextInt(8)+ " AC";
                    break;
                default:
                    ac = "+2 AC";
            }
            cost = 250 + RANDOM.nextInt(1000);
        } 
        else if (type.equals("Shield")){
            name = pick(List.of("Shield", "Sentinel Shield", "Animated Shield", "Spellguard Shield"));
            switch (name) {
                case "Shield":
                    ac = "+2 AC";
                    break;
                case "Sentinel Shield":
                    ac = "+5 AC";
                    break;
                case "Animated Shield":
                    ac = "+6 AC";
                    break;
                case "Plate":
                    ac = "+8 AC";
                    break;
                case "Spellguard Shield":
                    ac = "+6 AC";
                    break;
                default:
                    ac = "+2 AC";
            }
            cost = 50 + RANDOM.nextInt(1000);
        } 
        else if (type.equals("Ammunition")){
            name = pick(List.of("Needles", "Bolts", "Energy cells", "Arrows"));
            switch (name){
                case "Needles":
                case "Bolts":
                case "Arrows":
                    attack = "1d6 piercing";
                    break;
                case "Energy cells":
                    attack = "3d6 Radiant";
                    break;
                default:
                    attack = "2d6 damage";   
            }
            cost = 50 + RANDOM.nextInt(1000);
        }
        else{
            cost = 50 + RANDOM.nextInt(150);
        }
            
         
       
        String flavor = pick(List.of(
            "The market has lots of supplies to grab",
            "You found this in a chest",
            "Behind a old tree in the closest forest you found this",
            "What luck you have to have come across this."
        ));

        Map<String, Object> equip = new HashMap<>();
        equip.put("name", name);
        equip.put("type", type);
        equip.put("rarity", rarity);
        equip.put("attack", attack);
        equip.put("ac", ac);
        equip.put("cost", cost + " gp");
        equip.put("flavor", flavor);
        return equip;
    }

    private Map<String, Object> nameGen() {
        String species = pick(List.of("Human", "Elf", "Dwarf", "Gnome", "Halfling", "Tiefling", "Aasimar", "Dragonborn", "Goliath", "Orc"));
        String firstName = "";
        String lastName = "";
       switch (species){
        case "Human":
            firstName = pick(List.of("Alden", "Lyra", "Garrick", "Lucian", "Ash", "Quinn", "Althea", "Theren", "Cedric", "Wren"));
            lastName = pick(List.of("Ashford", "Crestfall", "Latavia", "Ruic", "Vadair", "Thorne", "Colas", "Vitali", "Morric", "Ravenholm"));
            break;
        case "Elf":
            firstName = pick(List.of("Ivellios", "Thorin", "Torbera", "Dagnal", "Diesa", "Harbek", "Oskar", "Dain", "Eldeth", "Orin"));
            lastName = pick(List.of("Amakiir", "Galanodel", "Holimion", "Liadon", "Naïlo", "Meliamne", "Xiloscient", "Siannodel", "Sylvaranth", "Floshem"));
            break;
        case "Dwarf":
            firstName = pick(List.of("Flint", "Beiro", "Ielenia", "Quelenna", "Vadania", "Elen", "Nyx", "Caer", "Silaqui", "Varis"));
            lastName = pick(List.of("Battlehammer", "Frostbeard", "Fireforge", "Fireheart", "Blackbanner", "Copperhearth", "Quarrymaster", "Shattershield", "Ironstar", "Rustfire"));
            break;
        case "Gnome":
            firstName = pick(List.of("Bix", "Pip", "Twig", "Wisp", "Roondar", "Kellen", "Breena", "Lilli", "Orla", "Roywyn"));
            lastName = pick(List.of("Beren", "Folkor", "Murnig", "Nackle", "Raulnor", "Timbers", "Boffin", "Fabblestabble", "Glittergem", "Leffery"));
            break;
        case "Halfling":
            firstName = pick(List.of("Alton", "Corrin", "Andry", "Cora", "Portia", "Eldon", "Osborn", "Merric", "Finnan", "Finnan"));
            lastName = pick(List.of("Brushgather", "Brushgather", "Greenbottle", "High-hill", "Hilltopple", "Leagallow", "Thorngage", "Tealeaf", "Underbough", "Tosscobble"));
            break;
        case "Tiefling":
            firstName = pick(List.of("Akmenos", "Criella", "Damakos", "Bryseis", "Orianna", "Iados", "Kairon", "Azazel", "Mal", "Zariel"));
            lastName = pick(List.of("Ashborn", "Truesong", "Dawnseeker", "Mordai", "Vaelis", "Ravencrest", "Blight", "Frostveil", "Mire", "Nightshade"));
            break;
        case "Aasimar":
            firstName = pick(List.of("Arael", "Drinma", "Nijena", "Cernan", "Zaigan", "Tural", "Imesah", "Niramour", "Arken", "Lux"));
            lastName = pick(List.of("Starfall", "Pureheart", "Gracewind", "Silverwing", "Zaigan", "Wyran", "Valtyra", "Ondrea", "Duskfeather", "Cronwier"));
            break;
        case "Dragonborn":
            firstName = pick(List.of("Balasar", "Nadarr", "Harann", "Rhogar", "Kava", "Nala", "Pyre", "Drak", "Ember", "Thava"));
            lastName = pick(List.of("Daardendrian", "Delmirev", "Myastan", "Norixius", "Stormscale", "Cinderclaw", "Prismscale", "Sora", "Starshard", "Voidcrest"));
            break;
        case "Goliath":
            firstName = pick(List.of("Aukan", "Pethani", "Orilo", "Pethani", "Uthal", "Kaelen", "Maluk", "Thalai", "Nalla", "Maveith"));
            lastName = pick(List.of("Thuliaga", "Stoneborn", "Vaelithino", "Elanithino", "Kalagiano", "Skywatcher", "Rimewalker", "Miststride", "Windcaller", "Granitefist"));
            break;
        case "Orc":
            firstName = pick(List.of("Mog", "Gorak", "Holg", "Dench", "Volen", "Grisha", "Raga", "Yevelda", "Kor", "Thar"));
            lastName = pick(List.of("Bloodfist", "Grimscar", "Redfang", "Wolfbrother", "Skullcleaver", "Stonefist", "Icehunt", "Deathmoon", "Brokenbone", "Maruk"));
            break;
        
       }
       
        
        String flavor = pick(List.of(
            "This name seems familiar",
            "A name of old",
            "A name once known, now lost",
            "A name written in a dead language sends shivers down the spine", 
            "The name of an old friend"
        ));

        Map<String, Object> name = new LinkedHashMap<>();
        name.put("firstName", firstName);
        name.put("lastName", lastName);
        name.put("species", species);
        name.put("flavor", flavor);
        return name;
    }

    private Map<String, Object> genNpc() {
        Map<String, Object> base = nameGen();
        String characterType = pick(List.of(
            "Barkeep", "Minstrel", "Scout", "Informant", "Sailor",
            "Pirate", "King", "Princess", "Scholar", "Herbalist", "Apothecary", "Blacksmith", "Merchant", "Alchemist", "Guard", "Adventurer", "Cartographer"
        ));

        String title = pick(List.of("The Iron Cleve", "The Raging Mountain", "The Shadow", "The Fallen", "The Unbroken", "The Infallable", "The Cold One", "The Forgotten"));
        int level = 1 + RANDOM.nextInt(19);
        int hp = 8 + level * 5 + RANDOM.nextInt(30);
        int ac = 14 + RANDOM.nextInt(6);
        int xp = 500 * level * level;

        Map<String, Object> npc = new HashMap<>();
        npc.put("characterType", characterType);
        npc.put("name", base.get("firstName") + " " + base.get("lastName").toString());
        npc.put("species", base.get("species"));
        npc.put("title", title);
        npc.put("level", level);
        npc.put("hp", hp);
        npc.put("ac", ac);
        npc.put("xp", xp);
        npc.put("flavor", base.get("flavor"));
        return npc;
    }

    private Map<String, Object> genCharacter() {
        Map<String, Object> base = nameGen();
        String classType = pick(List.of(
            "Wizard", "Bard", "Fighter", "Paladin", "Cleric",
            "Sorcerer", "Warlock", "Druid", "Ranger", "Blood Hunter", "Barbarian", "Monk", "Rogue", "Artificer" ));

        int level = 1;
        int hp = ThreadLocalRandom.current().nextInt(6, 14 + 1);
        int ac = ThreadLocalRandom.current().nextInt(10, 14 + 1);
            

        Map<String, Object> npc = new HashMap<>();
        npc.put("class", classType);
        npc.put("name", base.get("firstName") + " " + base.get("lastName").toString());
        npc.put("species", base.get("species"));
        npc.put("level", level);
        npc.put("hp", hp);
        npc.put("ac", ac);
        return npc;
    }
}



