package game;

/**
 * Wear command - allows the player to equip armor/clothing items
 */
public class Wear implements Command {

	private String itemName;

	@Override
	public String getCommand() {
		return "wear";
	}

	/**
	 * Parse the input to extract the item name to wear
	 * @param words The command input split into words
	 */
	@Override
	public void parseInput(String[] words) {
		if (words.length > 1) {
			// Join all words after "wear" to handle multi-word item names
			String result = "";
			for (int i = 1; i < words.length; i++) {
				if (i > 1) result += " ";
				result += words[i];
			}
			itemName = result.toLowerCase();
		} else {
			itemName = null;
		}
	}

	/**
	 * Executes the wear command. Equips an item from the player's inventory.
	 */
	@Override
	public void doCommand(Room r, Game g) {
		if (itemName == null || itemName.isEmpty()) {
			System.out.println("What do you want to wear?");
			return;
		}

		// Find the item in the player's inventory
		Item itemToWear = null;
		for (Item item : g.getInventory()) {
			if (item.toString().toLowerCase().contains(itemName) ||
			    item.description().toLowerCase().contains(itemName)) {
				itemToWear = item;
				break;
			}
		}

		if (itemToWear == null) {
			System.out.println("You don't have that item in your inventory.");
			return;
		}

		// Check if the item is wearable (armor, boots, cloak)
		if (!(itemToWear instanceof Armor || itemToWear instanceof Boots ||
		      itemToWear instanceof Cloak)) {
			System.out.println("You can't wear that item.");
			return;
		}

		// Equip the item
		g.equipItem(itemToWear);
		System.out.println("You equipped the " + itemToWear.toString() + ".");
	}
}
