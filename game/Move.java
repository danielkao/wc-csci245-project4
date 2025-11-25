package game;

/**
 * Move command - allows the player to move between rooms
 * Handles various movement syntax like "go north" or "go to town"
 */
public class Move implements Command {

	private String destination;

	@Override
	public void parseInput(String[] words) {
		// Handle "go to [destination]" or "go [destination]"
		String dest = "";
		if (words.length > 1) {
			// Check if second word is "to"
			int startIndex = words[1].equals("to") ? 2 : 1;

			// Join remaining words as destination
			if (startIndex < words.length) {
				for (int i = startIndex; i < words.length; i++) {
					if (i > startIndex) {
						dest += " ";
					}
					dest += words[i];
				}
			}
		}
		this.destination = dest;
	}

	@Override
	public String getCommand() {
		return "go";
	}

	/**
	 * Executes the move command. Moves the player to a neighboring room.
	 * @param r The current room
	 * @param g The game instance
	 */
	@Override
	public void doCommand(Room r, Game g) {
		if (destination == null || destination.trim().isEmpty()) {
			System.out.println("Go where? Try 'go [location]' or just type a location name.");
			System.out.println("Available exits:");
			r.listNeighbors();
			return;
		}

		// Check if the destination exists as a neighbor
		if (r.hasNeighbor(destination)) {
			Room next = r.getNeighbor(destination);

			// Check if the destination room is locked
			if (next.isLocked()) {
				System.out.println("The " + next.getName() + " is locked. You need a key.");
				return;
			}

			// Move to the new room
			g.setCurrentRoom(next);
			System.out.println("You go to " + next.getName() + ".");
		} else {
			System.out.println("You can't go to '" + destination + "' from here.");
			System.out.println("Available exits:");
			r.listNeighbors();
		}
	}
}
