package game;

import java.util.*;

/**
 * Room.java
 *
 * Class to model a room in the game.
 *
 * @author Thomas VanDrunen
 * Wheaton College, CS 245, Spring 2007
 * Lab 5
 * Feb 8, 2007
 */

public class Room {
	
	
    /**
     * Rooms adjacent to this one, to which there is a door.
     */
    private HashMap<String, Room> neighbors;


    
    /**
     * A description of this room.
     */
    private String description;
    
    /**
     * Boolean to store whether or not the room needs a key to unlock it.
     */
    private boolean locked;

    /**
     * Constructor with locking option.
     * @param name The name of this room
     * @param description A String describing this room to the user
     * @param locked Whether this room starts locked
     */
    public Room(String name, String description, boolean locked) {
        this.name = name;
        this.description = description;
        this.neighbors = new HashMap<>();
        this.items = new ArrayList<>();
        this.npcs = new ArrayList<>();
        this.locked = locked;
    }
    
    /**
     * An ArrayList of items in the room.
     */
    private ArrayList<Item> items;

    /**
     * An ArrayList of NPCs in the room.
     */
    private ArrayList<NPC> npcs;

    private String name;
    /**
     * Constructor.
     * @param name The name of this room (e.g., "Garden", "Kitchen")
     * @param description A String describing this room to the user.
     */
    public Room(String name, String description) {
    	this.name = name;
    	this.description = description;
    	this.neighbors = new HashMap<>();
    	this.items = new ArrayList<>();
    	this.npcs = new ArrayList<>();
    	this.locked = false;
    }
    
    /**
     * Methods for added "doors"-- direction connections to other rooms.
     */
    public void addNeighbor(String direction, Room room) { 
    	neighbors.put(direction, room);
    }
    
    /**
     * Method to search the room for items.
     * @return True if the room contains items, false otherwise.
     */
    public boolean search() {
    	if (items == null || items.isEmpty()) {
    		return false;
    	}
    	return true;
    }
    
    /**
     * Method to add an item to the room (either when creating room, or if player drops item in the room).
     * @param item The item to add to the room.
     */
    public void addItem(Item item) {
    	items.add(item);
    }
    
    /**
     * Method to remove an item from the room (i.e., picked up by player).
     * @param item The item to be removed from the room.
     */
    public void removeItem(Item item) {
    	if (items.contains(item)) {
    		items.remove(item);
    	}
    }

    /**
     * Method to get the list of items in the room.
     * @return The ArrayList of items in the room.
     */
    public ArrayList<Item> getItems() {
    	return items;
    }

    /**
     * Method to add an NPC to the room.
     * @param npc The NPC to add to the room.
     */
    public void addNPC(NPC npc) {
    	npcs.add(npc);
    }

    /**
     * Method to remove an NPC from the room.
     * @param npc The NPC to be removed from the room.
     */
    public void removeNPC(NPC npc) {
    	if (npcs.contains(npc)) {
    		npcs.remove(npc);
    	}
    }

    /**
     * Method to get the list of NPCs in the room.
     * @return The ArrayList of NPCs in the room.
     */
    public ArrayList<NPC> getNPCs() {
    	return npcs;
    }
    
    /**
     * Method to retrieve whether or not the room needs a key to be unlocked.
     * @return The value of the boolean stored by the Room object.
     */
    public boolean isLocked() {
    	return locked;
    }

    /**
     * Method to unlock the room.
     */
    public void unlock() {
    	this.locked = false;
    }
    
    /**
     * Method to list the neighboring rooms to this room.
     */
    public void listNeighbors() {
    	if (neighbors.isEmpty()) {
    		System.out.println("  (No exits available)");
    		return;
    	}

    	// Group by destination room to avoid duplicates
    	java.util.Set<Room> uniqueRooms = new java.util.HashSet<>();
    	for (Room room : neighbors.values()) {
    		uniqueRooms.add(room);
    	}

    	// Print each unique destination
    	for (Room destination : uniqueRooms) {
    		System.out.println("  -> " + destination.getName());
    	}
    }
    
    public Room getNeighbor(String s) {
    	return neighbors.get(s);
    }
    
    public String description() {
    	return description;
    }

    public String getName() {
    	return name;
    }
    
    /**
     * Method to print out this room.
     * @return The name of the room.
     */
    public String toString() {
    	return name;
    }
    /**
     * Methods to determine the rooms to which various
     * doors-- if they exist-- lead.
     */
    
    public boolean hasNeighbor(String s) {
    	return neighbors.keySet().contains(s);
    }

    /**
     * Method to get the neighbors map for this room.
     * @return The HashMap of neighboring rooms.
     */
    public HashMap<String, Room> getNeighbors() {
    	return neighbors;
    }

}
