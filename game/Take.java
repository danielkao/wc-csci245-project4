package game;

/**
 * Take command - allows the player to pick up items from the room
 */
public class Take implements Command {

	private String itemName;

	@Override
	public String getCommand() {
		return "take";
	}

	@Override
	public void parseInput(String[] words) {
		// Handle "take [item]" or "get [item]"
		if (words.length > 1) {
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
	 * Executes the take command. Picks up an item from the room.
	 */
	public void doCommand(Room r, Game g) {
		if (itemName == null || itemName.isEmpty()) {
			System.out.println("What do you want to take?");
			return;
		}

		// Check if the room has any items
		if (r.getItems().isEmpty()) {
			System.out.println("There's nothing here to take.");
			return;
		}

		// Look for the item in the room
		Item foundItem = null;
		// Remove "the" from the beginning if present
		String cleanItemName = itemName.toLowerCase().replaceFirst("^the\\s+", "");

		for (Item item : r.getItems()) {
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
			System.out.println("You don't see " + itemName + " here.");
			return;
		}

		// Remove from room and add to inventory
		r.removeItem(foundItem);
		g.addItem(foundItem);
		System.out.println("You picked up " + foundItem.description() + ".");
	}
}
