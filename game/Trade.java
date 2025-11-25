package game;

/**
 * Trade command - allows the player to trade items with NPCs
 */
public class Trade implements Command {

	private String npcName;

	@Override
	public String getCommand() {
		return "trade";
	}

	/**
	 * Parse the input to extract the NPC name for trading
	 * @param words The command input split into words
	 */
	@Override
	public void parseInput(String[] words) {
		// Handle "trade [npc]" or "trade with [npc]"
		if (words.length > 1) {
			int startIndex = 1;
			// Skip "with" if present
			if (words.length > 2 && words[1].equalsIgnoreCase("with")) {
				startIndex = 2;
			}

			// Join remaining words as NPC name using string concatenation
			npcName = "";
			for (int i = startIndex; i < words.length; i++) {
				if (i > startIndex) {
					npcName += " ";
				}
				npcName += words[i];
			}
		} else {
			npcName = null;
		}
	}

	/**
	 * Executes the trade command. Trades items with an NPC.
	 */
	public void doCommand(Room r, Game g) {
		// Check if there are NPCs in the room
		if (r.getNPCs() == null || r.getNPCs().isEmpty()) {
			System.out.println("There's nobody here to trade with.");
			return;
		}

		// If no name specified and only one NPC, trade with them
		if (npcName == null || npcName.trim().isEmpty()) {
			if (r.getNPCs().size() == 1) {
				performTrade(r.getNPCs().get(0), g);
			} else {
				System.out.println("There are multiple people here. Who do you want to trade with?");
				for (NPC npc : r.getNPCs()) {
					System.out.println("  - " + npc.getName());
				}
			}
			return;
		}

		// Find the NPC by name (case-insensitive partial match)
		NPC targetNPC = null;
		for (NPC npc : r.getNPCs()) {
			if (npc.getName().toLowerCase().contains(npcName.toLowerCase()) ||
			    npcName.toLowerCase().contains(npc.getName().toLowerCase())) {
				targetNPC = npc;
				break;
			}
		}

		if (targetNPC != null) {
			performTrade(targetNPC, g);
		} else {
			System.out.println("You don't see anyone named '" + npcName + "' here.");
		}
	}

	/**
	 * Performs the actual trade with an NPC
	 */
	private void performTrade(NPC npc, Game g) {
		// Check if NPC wants to trade
		if (npc.getWants() == null) {
			System.out.println(npc.getName() + " doesn't want to trade anything.");
			return;
		}

		// Check if NPC has something to give
		if (npc.getItem() == null) {
			System.out.println(npc.getName() + " doesn't have anything to trade.");
			return;
		}

		// Check if player has the item the NPC wants
		Item wantedItem = npc.getWants();
		boolean hasItem = false;

		for (Item item : g.getInventory()) {
			if (item.toString().equals(wantedItem.toString())) {
				hasItem = true;
				break;
			}
		}

		if (!hasItem) {
			System.out.println(npc.getName() + " says: \"I want " + wantedItem.toString() +
			                   ", but you don't have it.\"");
			npc.interact(); // Show what they're looking for
			return;
		}

		// Perform the trade
		System.out.println(npc.getName() + " says: \"Ah, you have " + wantedItem.toString() +
		                   "! Here, take this " + npc.getItem().toString() + " in exchange.\"");

		npc.takeItem();  // Remove the wanted item from player's inventory
		npc.giveItem();  // Give the NPC's item to the player

		System.out.println("\nYou traded " + wantedItem.description() +
		                   " for " + npc.getItem().description() + ".");
	}
}
