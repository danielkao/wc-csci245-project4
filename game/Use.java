package game;

/**
 * Use command - allows the player to use items from their inventory
 */
public class Use implements Command {

	private String itemName;

	@Override
	public String getCommand() {
		return "use";
	}

	@Override
	public void parseInput(String[] words) {
		// Handle "use [item]" or "dig" (which uses shovel)
		if (words[0].equals("dig")) {
			this.itemName = "shovel";
		} else if (words.length > 1) {
			// Join remaining words as item name using string concatenation
			this.itemName = "";
			for (int i = 1; i < words.length; i++) {
				if (i > 1) {
					this.itemName += " ";
				}
				this.itemName += words[i];
			}
		} else {
			this.itemName = "";
		}
	}

	/**
	 * Executes the use command. Uses an item from the player's inventory.
	 */
	public void doCommand(Room r, Game g) {
		if (itemName == null || itemName.isEmpty()) {
			System.out.println("What do you want to use?");
			return;
		}

		// Check if the player has any items
		if (g.getInventory().isEmpty()) {
			System.out.println("You don't have anything to use.");
			return;
		}

		// Look for the item in inventory
		Item foundItem = null;
		// Remove "the" from the beginning if present
		String cleanItemName = itemName.toLowerCase().replaceFirst("^the\\s+", "");

		for (Item item : g.getInventory()) {
			String itemStr = item.toString().toLowerCase();
			String itemDesc = item.description().toLowerCase();

			if (itemStr.contains(cleanItemName) ||
			    itemDesc.contains(cleanItemName) ||
			    itemStr.replaceFirst("^the\\s+", "").contains(cleanItemName)) {
				foundItem = item;
				break;
			}
		}

		if (foundItem == null) {
			System.out.println("You don't have " + itemName + ".");
			return;
		}

		// Use the item
		foundItem.use();
	}
}
