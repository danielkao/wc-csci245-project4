package game;

public interface Command {

	/**
	 * Get the command name
	 * @return The string that triggers this command
	 */
	public String getCommand();

	/**
	 * Executes the command
	 * @param r The current room
	 * @param g The game instance
	 */
	public void doCommand(Room r, Game g);

	/**
	 * Parse the input words to extract any parameters the command needs
	 * @param words The input split into a String array
	 */
	public void parseInput(String[] words);

}
