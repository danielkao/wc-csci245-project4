package game;

/**
 * Back command - allows the player to return to the previous room
 */
public class Back implements Command {

	@Override
	public String getCommand() {
		return "back";
	}

	@Override
	public void parseInput(String[] words) {
		// Back command doesn't need parameters
	}

	/**
	 * Executes the back command. Moves the player to the previous room.
	 * @param r The current room (unused)
	 * @param g The game instance
	 */
	@Override
	public void doCommand(Room r, Game g) {
		Room previousRoom = g.getPreviousRoom();

		if (previousRoom == null) {
			System.out.println("You haven't been anywhere yet. There's nowhere to go back to.");
			return;
		}

		// Move back to the previous room
		g.setCurrentRoom(previousRoom);
		System.out.println("You go back to " + previousRoom.getName() + ".");
	}
}
