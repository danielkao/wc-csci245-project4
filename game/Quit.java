package game;

/**
 * Quit command - allows the player to exit the game
 */
public class Quit implements Command {

	@Override
	public String getCommand() {
		return "Quit";
	}

	@Override
	public void parseInput(String[] words) {
		// Quit command doesn't need parameters
	}

	/**
	 * Executes the quit command. Ends the game.
	 * @param r The current room (unused)
	 * @param g The game instance
	 */
	@Override
	public void doCommand(Room r, Game g) {
		System.out.println("Thanks for playing!");
		g.finishGame();
	}
}
