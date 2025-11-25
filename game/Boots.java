package game;

/**
 * Boots class - protective footwear
 */
public class Boots implements Item {

	private String description;

	/**
	 * Constructor for Boots
	 */
	public Boots() {
		this.description = "A pair of sturdy leather boots that were once for sale in the merchant's shop. They're well-crafted and still in good condition.";
	}

	/**
	 * Getter method for the description of the boots.
	 * @return The description of the boots.
	 */
	public String description() {
		return description;
	}

	/**
	 * Method to allow the player to use the boots.
	 */
	public void use() {
		System.out.println("You put on the leather boots. They fit perfectly and feel comfortable.");
		System.out.println("These boots will help protect your feet and give you better footing in combat...");
	}

	/**
	 * Get the name of the boots
	 * @return The name of the boots
	 */
	@Override
	public String toString() {
		return "Leather Boots";
	}
}
