package game;

/**
 * Armor class - a piece of protective armor
 */
public class Armor implements Item {

	private String description;

	/**
	 * Constructor for Armor
	 */
	public Armor() {
		this.description = "A sturdy piece of iron armor, forged by a skilled blacksmith.";
	}

	/**
	 * Getter method for the description of the armor.
	 * @return The description of the armor.
	 */
	public String description() {
		return description;
	}

	/**
	 * Method to allow the player to use the armor.
	 */
	public void use() {
		System.out.println("You put on the iron armor. It feels heavy but protective.");
		System.out.println("This armor should help defend you against attacks...");
	}

	/**
	 * Get the name of the armor
	 * @return The name of the armor
	 */
	@Override
	public String toString() {
		return "Iron Armor";
	}
}
