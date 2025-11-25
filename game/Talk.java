package game;

/**
 * Talk command - allows the player to speak with NPCs
 * NPCs provide dialogue, hints, and quest information
 */
public class Talk implements Command {

	private String npcName;

	@Override
	public String getCommand() {
		return "Talk";
	}

	/**
	 * Parse the input to extract the NPC name
	 * @param words The command input split into words
	 */
	@Override
	public void parseInput(String[] words) {
		// Extract the NPC name from the command
		// "talk merchant" or "talk to merchant" or "talk frightened merchant"
		if (words.length > 1) {
			// Skip "to" if present
			int startIndex = 1;
			if (words.length > 2 && words[1].equalsIgnoreCase("to")) {
				startIndex = 2;
			}

			// Join the rest of the words as the NPC name using string concatenation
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
	 * Executes the talk command. Initiates dialogue with an NPC.
	 * @param r The current room
	 * @param g The game instance
	 */
	@Override
	public void doCommand(Room r, Game g) {
		if (r.getNPCs() == null || r.getNPCs().isEmpty()) {
			System.out.println("There's nobody here to talk to.");
			return;
		}

		// If no name specified, talk to the first NPC in the room
		if (npcName == null || npcName.trim().isEmpty()) {
			if (r.getNPCs().size() == 1) {
				NPC npc = r.getNPCs().get(0);
				System.out.println(npc.getName() + " says: \"" + npc.getMessage() + "\"");

				// Check if this is the elder and set the flag
				if (npc.getName().toLowerCase().contains("elder") && !g.hasTalkedToElder()) {
					g.setTalkedToElder();
					System.out.println("\n[You now know about the Ancient Sword on the Mountain Peak!]");
				}
			} else {
				System.out.println("There are multiple people here. Who do you want to talk to?");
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
			System.out.println(targetNPC.getName() + " says: \"" + targetNPC.getMessage() + "\"");

			// Check if this is the elder and set the flag
			if (targetNPC.getName().toLowerCase().contains("elder") && !g.hasTalkedToElder()) {
				g.setTalkedToElder();
				System.out.println("\n[You now know about the Ancient Sword on the Mountain Peak!]");
			}
		} else {
			System.out.println("You don't see anyone named '" + npcName + "' here.");
		}
	}
}
