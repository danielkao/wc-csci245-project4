package game;

import java.util.List;

/**
 * Inventory command - displays the player's current inventory
 */
public class Inventory implements Command {

	@Override
	public String getCommand() {
		return "inventory";
	}

	@Override
	public void parseInput(String[] words) {
		// Inventory command doesn't need parameters
	}

	/**
	 * Displays all items in the player's inventory.
	 */
	@Override
	public void doCommand(Room r, Game g) {
		// Static type is List ADT
		List<Item> items = g.getInventory();
		List<Item> equipped = g.getEquippedItems();

		if (items.isEmpty()) {
			System.out.println("Your inventory is empty.");
		} else {
			System.out.println("\n=== INVENTORY ===");

			// Show equipped items first (i.e., cloak, armor, boots)
			if (!equipped.isEmpty()) {
				System.out.println("\nCurrently Wearing:");
				for (Item item : equipped) {
					System.out.println("  [WEARING] " + item.toString() + " - " + item.description());
				}
			}

			// Show items in inventory (unequipped)
			boolean hasUnequippedItems = false;
			for (Item item : items) {
				if (!equipped.contains(item)) {
					if (!hasUnequippedItems) {
						System.out.println("\nIn Your Inventory:");
						hasUnequippedItems = true;
					}
					System.out.println("  - " + item.toString() + " - " + item.description());
				}
			}

			if (!hasUnequippedItems && !equipped.isEmpty()) {
				System.out.println("\nIn Your Inventory:");
				System.out.println("  (empty)");
			}

			System.out.println();
		}
	}
}
