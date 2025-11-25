package game;

public class Help implements Command {


	public String getCommand() {
		return "help";
	}

	@Override
	public void parseInput(String[] words) {
		// Help command doesn't need parameters
	}

	@Override
	public void doCommand(Room r, Game g) {
		System.out.println("\n=== HELP ===");
		System.out.println("Available commands:");
		System.out.println("  help  - Show this help message");
		System.out.println("  look  - Look around the current room");
		System.out.println("  go [location] - Move to a location (e.g., 'go town' or 'go clearing')");
		System.out.println("  [location] - You can also just type a location name to move there");
		System.out.println("  take/get/grab [item] - Pick up an item");
		System.out.println("  inventory/inv/i - View your inventory");
		System.out.println("  wear/equip [item] - Wear armor or clothing");
		System.out.println("  use [item] - Use an item from your inventory");
		System.out.println("  dig - Dig with a shovel (if you have one)");
		System.out.println("  talk [npc] - Talk to an NPC");
		System.out.println("  trade [npc] - Trade with an NPC");
		System.out.println("  fight/attack [enemy] - Engage in combat with an enemy");
		System.out.println("  back - Go back to the previous room");
		System.out.println("  quit  - Exit the game");
		System.out.println("\nAvailable exits from here:");
		r.listNeighbors();
		System.out.println();
	}
}
