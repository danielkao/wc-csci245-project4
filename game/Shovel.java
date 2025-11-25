package game;

/**
 * Shovel class - an item that can be used to dig
 */
public class Shovel implements Item {

	private String description;
	private boolean hasUsed;

	/**
	 * Constructor for Shovel
	 */
	public Shovel() {
		this.description = "a rusty shovel";
		this.hasUsed = false;
	}

	/**
	 * Getter method for the description of the shovel.
	 * @return The description of the shovel.
	 */
	public String description() {
		return description;
	}

	/**
	 * Method to use the shovel to dig in the current room.
	 */
	public void use() {
		Game game = Game.getInstance();
		Room currentRoom = game.getCurrentRoom();

		// Check if we're in the clearing
		if (currentRoom.getName().equals("Forest Clearing")) {
			if (hasUsed) {
				System.out.println("You've already dug here. There's nothing else to find.");
				return;
			}

			System.out.println("You dig into the soft earth with your shovel...");
			System.out.println("After a few moments, you unearth an old iron key!");
			System.out.println("The key is now on the ground. You can pick it up.");

			// Create the key and add it to the room
			Key key = new Key("an old iron key");
			currentRoom.addItem(key);
			hasUsed = true;
		} else {
			System.out.println("You dig around but don't find anything interesting here.");
		}
	}

	/**
	 * Get the name of the shovel
	 * @return The description of the shovel
	 */
	@Override
	public String toString() {
		return description;
	}
}
