package game;

/**
 * Sword class - a powerful legendary weapon required to fight the Godslayer
 */
public class Sword implements Item {

	private String description;

	/**
	 * Constructor for Sword
	 */
	public Sword() {
		this.description = "A legendary sword with intricate engravings. It seems to hum with ancient power.";
	}

	/**
	 * Getter method for the description of the sword.
	 * @return The description of the sword.
	 */
	public String description() {
		return description;
	}

	/**
	 * Method to allow the player to use the sword.
	 */
	public void use() {
		System.out.println("You grip the sword tightly. Its weight feels right in your hand.");
		System.out.println("This blade could be used to defeat powerful enemies...");
	}

	/**
	 * Get the name of the sword
	 * @return The name of the sword
	 */
	@Override
	public String toString() {
		return "Ancient Sword";
	}
}
