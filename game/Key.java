package game;

/**
 * Key class - an item used to unlock locked rooms
 */
public class Key implements Item {

	private String description;

	/**
	 * Constructor for Key
	 * @param description The description of the key
	 */
	public Key(String description) {
		this.description = description;
	}

	/**
	 * Getter method for the description of the key.
	 * @return The description of the key and the room it should be used in.
	 */
	public String description() {
		return description;
	}

	/**
	 * Method to allow the player to use the key to unlock a locked room.
	 */
	public void use() {
		Game game = Game.getInstance();
		Room currentRoom = game.getCurrentRoom();

		// Check if there's a locked neighbor
		boolean foundLockedRoom = false;
		for (Room neighbor : currentRoom.getNeighbors().values()) {
			if (neighbor.isLocked()) {
				neighbor.unlock();
				System.out.println("You use the key to unlock the " + neighbor.getName() + "!");
				game.removeItem(this);
				foundLockedRoom = true;
				break;
			}
		}

		if (!foundLockedRoom) {
			System.out.println("There's nothing to unlock here.");
		}
	}

	/**
	 * Get the string representation of the key
	 * @return The description of the key
	 */
	@Override
	public String toString() {
		return description;
	}
}