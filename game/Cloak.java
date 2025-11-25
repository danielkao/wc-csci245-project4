package game;

/**
 * Cloak class - a magical protective cloak
 */
public class Cloak implements Item {

	private String description;

	/**
	 * Constructor for Cloak
	 */
	public Cloak() {
		this.description = "A shimmering magical cloak that seems to ripple with ethereal energy. It was likely owned by someone of great importance in this manor.";
	}

	/**
	 * Getter method for the description of the cloak.
	 * @return The description of the cloak.
	 */
	public String description() {
		return description;
	}

	/**
	 * Method to allow the player to use the cloak.
	 */
	public void use() {
		System.out.println("You drape the magical cloak over your shoulders. It feels weightless yet incredibly protective.");
		System.out.println("Ancient magic flows through the fabric, creating a shimmering barrier around you...");
	}

	/**
	 * Get the name of the cloak
	 * @return The name of the cloak
	 */
	@Override
	public String toString() {
		return "Magical Cloak";
	}
}
