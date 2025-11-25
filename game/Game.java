package game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Game.java
 *
 * Class to model the game as a collection of rooms. The
 * rooms are organized as a graph, and the Room objects
 * are nodes in the graph.
 *
 * @author Thomas VanDrunen
 *         Wheaton College, CS 245, Spring 2007
 *         Lab 5
 *         Feb 8, 2007
 */

public class Game {

    /**
     * The current room the user is in. This serves to
     * purposes-- it is our only permanent connection to
     * the rooms in this game (the other rooms are reachable
     * by traversing this room's "doors"-- and it maintains
     * the state by representing the user's current location.
     */

    private static Game game;

    private Room currentRoom;

    /**
     * The previous room the player was in, used for "go back"
     */
    private Room previousRoom;

    /**
     * Keeps track of whether this game is over or not.
     */
    private boolean over;

    private ArrayList<Item> inventory;

    /**
     * Items that the player is currently wearing/equipped.
     */
    private ArrayList<Item> equippedItems;

    /**
     * Player's health points.
     */
    private int playerHealth;

    /**
     * Instance variable to the mountain peak room for placing sword
     */
    private Room mountainPeak;

    /**
     * Variable to track whether the player has talked to the elder.
     */
    private boolean talkedToElder;

    /**
     * Random number generator for NPC names.
     */
    private Random random;

    /**
     * Adjectives for scared NPCs.
     */
    private ArrayList<String> scaredAdjectives;

    /**
     * Generic titles for NPCs.
     */
    private ArrayList<String> villagerType;

    /**
     * Generic names for NPCs
     * 
     */
    private ArrayList<String> names;
    /**
     * Return the room in which the player is currently.
     */
    public Room getCurrentRoom() {
        return currentRoom;
    }

    /**
     * Return the previous room the player was in.
     */
    public Room getPreviousRoom() {
        return previousRoom;
    }

    /**
     * Constructor to set up the game world.
     */
    private Game() {

        names = new ArrayList<>();

        names.add("Isaiah");
        names.add("Thomas");
        names.add("Devin");
        names.add("Daniel");
        names.add("Eunice");
        names.add("Tyler");
        names.add("Kim");

        // Initialize instance of Random
        random = new Random();

        // Initialize scared adjectives
        scaredAdjectives = new ArrayList<>();

        scaredAdjectives.add("frightened");
        scaredAdjectives.add("terrified");
        scaredAdjectives.add("cowering");
        scaredAdjectives.add("trembling");
        scaredAdjectives.add("panicked");
        scaredAdjectives.add("fearful");
        scaredAdjectives.add("anxious");
        scaredAdjectives.add("nervous");
        scaredAdjectives.add("shaken");
        scaredAdjectives.add("petrified");
        scaredAdjectives.add("horrified");
        scaredAdjectives.add("alarmed");
        scaredAdjectives.add("worried");
        scaredAdjectives.add("distressed");
        scaredAdjectives.add("spooked");

        // Initialize generic titles
        villagerType = new ArrayList<>();
        villagerType.add("resident");
        villagerType.add("townsperson");
        villagerType.add("villager");
        villagerType.add("citizen");
        villagerType.add("inhabitant");
        villagerType.add("dweller");
        villagerType.add("local");
        villagerType.add("townsfolk");
        villagerType.add("neighbor");
        villagerType.add("occupant");
        /*
         * Create rooms with names and descriptions
         * Each connection can have multiple names
         */

        Room clearing = new Room("Forest Clearing",
                "You're in a peaceful clearing in the forest." +
                        "Sunlight filters through the tall trees and illuminates the path ahead of you.");

        Room townSquare = new Room("Town Square",
                "The once-bustling town square now lies eerily quiet. Abandoned carts and broken barrels " +
                        "litter the cobblestones. The doors of nearby houses stand slightly ajar, as if the residents "
                        +
                        "left in a hurry. A sense of dread hangs heavy in the air.",
                true);

        // Add shovel to the clearing
        Shovel shovel = new Shovel();
        clearing.addItem(shovel);

        Room mountain = new Room("Mountain Peak",
                "You stand atop a rocky mountain peak. The wind howls around you, and the view is breathtaking. " +
                        "Ancient stone markers suggest this place holds great significance. " +
                        "To the north, a dark castle looms ominously against the sky.");

        // Store reference to mountain for conditional sword placement
        this.mountainPeak = mountain;

        // Create the Godslayer's castle
        Room castle = new Room("Dark Castle",
                "You enter a massive stone castle shrouded in darkness. Torches flicker along the walls, " +
                        "casting eerie shadows. The air feels thick with malevolent energy. " +
                        "At the far end of the throne room stands a towering figure in dark armor - the Godslayer himself.");

        // Add the Godslayer boss to the castle
        Godslayer godslayerBoss = new Godslayer();
        castle.addNPC(godslayerBoss);

        // Create abandoned house rooms
        Room merchantHouse = new Room("Old Merchant's House",
                "This merchant's house is dimly lit, with dusty shelves and overturned furniture. " +
                        "A figure huddles in the corner, watching you nervously.");

        Room smithy = new Room("Abandoned Smithy",
                "The smithy's forge has long gone cold. Rust-covered tools hang on the walls. " +
                        "Someone is hiding behind the old anvil, trembling.");

        Room cottage = new Room("Boarded Up Cottage",
                "Wooden planks cover most of the windows. The interior is cramped and dark. " +
                        "An elderly person sits at a broken table, looking at you with desperate eyes.");

        Room manor = new Room("Crumbling Manor",
                "This once-grand manor has seen better days. Cracked paintings line the walls, " +
                        "and the floorboards creak ominously. A frightened soul cowers near the fireplace.");

        // Add useful items to the abandoned houses for combat preparation
        // Merchant house has boots that were once for sale
        Boots merchantBoots = new Boots();
        merchantHouse.addItem(merchantBoots);

        // Manor has a magical cloak
        Cloak magicalCloak = new Cloak();
        manor.addItem(magicalCloak);

        // Create NPCs with godslayer dialogue and quests
        // Merchant - gives a subtle hint 
        String merchantName = names.get(random.nextInt(names.size()));
        NPC merchant = new NPC(
                merchantName,
                "Please... don't hurt me! The godslayer... he came through here days ago. " +
                        "Took everything of value. Some of us are still hiding. " +
                        "If you're looking for answers, try the old cottage. Someone there might need help.",
                "trembling merchant clutching an empty coin purse",
                null,
                null);
        merchantHouse.addNPC(merchant);

        // Blacksmith - talks about the godslayer and hints about the quest 
        // Also trades armor for a shovel
        String smithName = names.get(random.nextInt(names.size()));
        Armor chestplate = new Armor();
        NPC smith = new NPC(
            smithName,
                "The godslayer... he destroyed everything! Pillaged our town, took our treasures. " +
                        "We barely escaped with our lives. Please, will you help us kill the godslayer? " +
                        "I have armor that I can trade you for a shovel - I need it to dig a hiding place. " +
                        "Someone in the cottage might know more about how to fight that monster...",
                "soot-covered blacksmith with fearful eyes",
                chestplate,
                shovel);
        smithy.addNPC(smith);

        // Elder in cottage - tells you about the sword on the mountain, boolean set to true after interaction
        NPC elder = new NPC(
                "Elder Javark",
                "You... you're not with the godslayer, are you? Good. Listen, when that monster " +
                        "fled our town, I saw him running toward the mountain. I believe he dropped something up there - looked like a sword. "
                        +
                        "If you can find that Ancient Sword, perhaps we can finally defend ourselves if he returns. " +
                        "The mountain peak to the east of the forest clearing - that's where you'll find it.",
                "village elder with a desperate and pleading expression in his eyes",
                null,
                null);
        cottage.addNPC(elder);

        // Manor resident - gives godslayer dialogue (traits randomized)
        NPC manorResident = new NPC(
                generateRandomNPCName(),
                "We're all hiding... the godslayer's rampage was terrible. He took everything, " +
                        "destroyed our livelihoods. Some say there's still hope if we can arm ourselves, " +
                        "but I don't know who could help with that...",
                "disheveled resident wrapped in tattered blankets",
                null,
                null);
        manor.addNPC(manorResident);

        over = false;
        inventory = new ArrayList<>();
        equippedItems = new ArrayList<>();
        playerHealth = 100; // Start with 100 health
        talkedToElder = false;
        random = new Random();

        // Set starting room
        currentRoom = clearing;

        // Set up connections with multiple names
        // From clearing, you can go to town or mountain
        clearing.addNeighbor("town", townSquare);
        clearing.addNeighbor("town square", townSquare);
        clearing.addNeighbor("north", townSquare);

        clearing.addNeighbor("mountain", mountain);
        clearing.addNeighbor("mountain peak", mountain);
        clearing.addNeighbor("east", mountain);

        // From mountain, you can go back to clearing or to the castle
        mountain.addNeighbor("clearing", clearing);
        mountain.addNeighbor("forest", clearing);
        mountain.addNeighbor("west", clearing);
        mountain.addNeighbor("down", clearing);

        mountain.addNeighbor("castle", castle);
        mountain.addNeighbor("dark castle", castle);
        mountain.addNeighbor("north", castle);

        // From castle, you can go back to mountain
        castle.addNeighbor("mountain", mountain);
        castle.addNeighbor("mountain peak", mountain);
        castle.addNeighbor("south", mountain);
        castle.addNeighbor("outside", mountain);
        castle.addNeighbor("exit", mountain);

        // From town, you can go back to clearing
        townSquare.addNeighbor("clearing", clearing);
        townSquare.addNeighbor("forest", clearing);
        townSquare.addNeighbor("south", clearing);

        // Connect houses to town square
        // Town square to merchant house
        townSquare.addNeighbor("merchant house", merchantHouse);
        townSquare.addNeighbor("merchant", merchantHouse);
        townSquare.addNeighbor("old merchant's house", merchantHouse);

        // Merchant house back to town square
        merchantHouse.addNeighbor("town square", townSquare);
        merchantHouse.addNeighbor("town", townSquare);
        merchantHouse.addNeighbor("outside", townSquare);
        merchantHouse.addNeighbor("out", townSquare);

        // Town square to smithy
        townSquare.addNeighbor("smithy", smithy);
        townSquare.addNeighbor("blacksmith", smithy);
        townSquare.addNeighbor("abandoned smithy", smithy);
        townSquare.addNeighbor("smith", smithy);

        // Smithy back to town square
        smithy.addNeighbor("town square", townSquare);
        smithy.addNeighbor("town", townSquare);
        smithy.addNeighbor("outside", townSquare);
        smithy.addNeighbor("out", townSquare);

        // Town square to cottage
        townSquare.addNeighbor("cottage", cottage);
        townSquare.addNeighbor("boarded cottage", cottage);
        townSquare.addNeighbor("boarded up cottage", cottage);

        // Cottage back to town square
        cottage.addNeighbor("town square", townSquare);
        cottage.addNeighbor("town", townSquare);
        cottage.addNeighbor("outside", townSquare);
        cottage.addNeighbor("out", townSquare);

        // Town square to manor
        townSquare.addNeighbor("manor", manor);
        townSquare.addNeighbor("crumbling manor", manor);

        // Manor back to town square
        manor.addNeighbor("town square", townSquare);
        manor.addNeighbor("town", townSquare);
        manor.addNeighbor("outside", townSquare);
        manor.addNeighbor("out", townSquare);

    }

    /**
     * Add an item to the player's inventory
     * @param item The item to add
     */
    public void addItem(Item item) {
        inventory.add(item);
    }

    /**
     * Remove an item from the player's inventory
     * @param item The item to remove
     */
    public void removeItem(Item item) {
        inventory.remove(item);
    }

    /**
     * Get the player's inventory
     * @return The list of items in the player's inventory
     */
    public List<Item> getInventory() {
        return inventory;
    }

    /**
     * Get the instance of the Game
     * @return The Game instance
     */
    public static Game getInstance() {
        if (game == null) {
            game = new Game();
        }
        return game;
    }

    /**
     * Is this game over or not?
     */
    public boolean isOver() {
        return over;
    }

    /**
     * Move into a different current room.
     */
    public void setCurrentRoom(Room newRoom) {
        this.previousRoom = this.currentRoom;
        this.currentRoom = newRoom;
    }

    /**
     * Indicate that the game is now over.
     */
    public void finishGame() {
        over = true;
    }

    /**
     * Check if the player has talked to the elder.
     */
    public boolean hasTalkedToElder() {
        return talkedToElder;
    }

    /**
     * Mark that the player has talked to the elder and place the sword.
     */
    public void setTalkedToElder() {
        this.talkedToElder = true;
        // Add the sword to the mountain peak when the player learns about it
        if (mountainPeak != null) {
            Sword ancientSword = new Sword();
            mountainPeak.addItem(ancientSword);
        }
    }

    /**
     * Get the mountain peak room reference.
     */
    public Room getMountainPeak() {
        return mountainPeak;
    }

    /**
     * Generate a random NPC name using scared adjectives and generic titles.
     * 
     * @return A randomly generated name like "Frightened Resident" or "Terrified
     *         Villager"
     */
    private String generateRandomNPCName() {
        String name = names.get(random.nextInt(names.size()));
        String adjective = scaredAdjectives.get(random.nextInt(scaredAdjectives.size()));
        String title = villagerType.get(random.nextInt(villagerType.size()));
        return name + " a " + adjective + " " + title;
    }

    /**
     * Equip an item. The item must already be in the player's inventory.
     * @param item The item to equip
     */
    public void equipItem(Item item) {
        if (!inventory.contains(item)) {
            return;
        }

        // Check if the item is already equipped
        if (equippedItems.contains(item)) {
            System.out.println("You are already wearing that.");
            return;
        }

        equippedItems.add(item);
    }

    /**
     * Unequip an item and return it to the regular inventory.
     * @param item The item to unequip
     */
    public void unequipItem(Item item) {
        equippedItems.remove(item);
    }

    /**
     * Get the list of equipped items.
     * @return The list of equipped items
     */
    public List<Item> getEquippedItems() {
        return equippedItems;
    }

    /**
     * Check if an item is equipped.
     * @param item The item to check
     * @return true if the item is equipped, false otherwise
     */
    public boolean isEquipped(Item item) {
        return equippedItems.contains(item);
    }

    /**
     * Get the player's current health.
     * @return The player's health points
     */
    public int getPlayerHealth() {
        return playerHealth;
    }

    /**
     * Deal damage to the player.
     * @param damage The amount of damage to deal
     */
    public void takeDamage(int damage) {
        playerHealth -= damage;
        if (playerHealth < 0) {
            playerHealth = 0;
        }
    }

    /**
     * Heal the player.
     * @param amount The amount of health to restore
     */
    public void heal(int amount) { // THE CODE FOR THIS IS WRITTEN, BUT NOT YET IMPLEMENTED (NO USE CASE)
        playerHealth += amount;
        if (playerHealth > 100) {
            playerHealth = 100; // Cap at max health
        }
    }
}