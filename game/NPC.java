package game;

/**
 * NPC class - represents non-player characters in the game
 * NPCs can provide dialogue, trade items, and offer quests
 */
public class NPC {
	
	private String name;
	private String message;
	private String description;
	private Item item;
	private Item wants;

	/**
	 * Constructor for NPC
	 * @param name The NPC's name
	 * @param message The dialogue the NPC says when talked to
	 * @param description A description of the NPC's appearance
	 * @param item The item the NPC offers in trade
	 * @param wants The item the NPC wants in trade
	 */
	public NPC(String name, String message, String description, Item item, Item wants) {
		this.name = name;
		this.message = message;
		this.description = description;
		this.item = item;
		this.wants = wants;
	}

	/**
	 * Get the NPC's dialogue message
	 * @return The message the NPC says
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * Get the NPC's name
	 * @return The NPC's name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Get the item the NPC wants in trade
	 * @return The item the NPC wants
	 */
	public Item getWants() {
		return wants;
	}

	/**
	 * Get the item the NPC has to give
	 * @return The item the NPC offers
	 */
	public Item getItem() {
		return item;
	}

	/**
	 * Give the NPC's item to the player
	 */
	public void giveItem() {
		Game.getInstance().addItem(item);
	}

	/**
	 * Take the item the NPC wants from the player
	 */
	public void takeItem() {
		Game.getInstance().removeItem(wants);
	}

	/**
	 * Get a string representation of the NPC
	 * @return The NPC's name and description
	 */
	public String toString() {
		return name + ", a " + description;
	}

	/**
	 * Display interaction dialogue based on the NPC's trade status
	 */
	public void interact() {
		if (wants != null && item != null) {
			System.out.println("I have " + item +  ". I want " + wants);
		}
		if (wants != null && item == null) { // SCAMMER NPC
			System.out.println("Bring me " + wants + " and you shall receive a surprise.");
		}
		if (item != null && wants == null) {
			System.out.println("I have a " + item + " for you.");
		}	
	}
}
