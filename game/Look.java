package game;

/**
 * Look command - allows the player to examine the current room
 * Shows room description, exits, items, and NPCs
 */
public class Look implements Command {

	@Override
	public String getCommand() {
		return "Look";
	}

	@Override
	public void parseInput(String[] words) {
		// Look command doesn't need parameters
	}

	/**
	 * Will list what's around you: room description, neighboring rooms, items, and NPCs
	 */
	public void doCommand(Room r, Game g) {

		// Display room description
		System.out.println(r.description() + " ");

		// Display neighboring rooms
		java.util.Map<String, Room> neighbors = r.getNeighbors();
		if (!neighbors.isEmpty()) {
			java.util.Set<Room> uniqueRooms = new java.util.HashSet<>();
			for (Room room : neighbors.values()) {
				uniqueRooms.add(room);
			}

			for (Room destination : uniqueRooms) {
				// Try to find the cardinal direction for this room
				String cardinalDir = findCardinalDirection(neighbors, destination);
				if (cardinalDir != null) {
					System.out.println("To the " + cardinalDir + " is the " + destination.getName() + ".");
				} else {
					// If no cardinal direction, just show the room name
					System.out.println("You can enter the " + destination.getName() + ".");
				}
			}
		}

		// Check for items and NPCs
		boolean hasItems = r.search();
		boolean hasNPCs = r.getNPCs() != null && !r.getNPCs().isEmpty();

		// Special case: Mountain Peak before talking to elder
		if (r == g.getMountainPeak() && !g.hasTalkedToElder()) {
			System.out.println("You're not quite sure what you should be looking for... maybe you should talk to someone.");
			return;
		}

		if (hasItems || hasNPCs) {
			if (hasItems) {
				System.out.print("You notice ");
				for (int i = 0; i < r.getItems().size(); i++) {
					System.out.print(r.getItems().get(i));
					if (i < r.getItems().size() - 2) {
						System.out.print(", ");
					} else if (i == r.getItems().size() - 2) {
						System.out.print(" and ");
					}
				}
				System.out.print(" on the floor");
				if (hasNPCs) {
					System.out.print(", and ");
				} else {
					System.out.println(".");
				}
			}

			if (hasNPCs) {
				if (!hasItems) {
					System.out.print("You see ");
				}
				for (int i = 0; i < r.getNPCs().size(); i++) {
					System.out.print(r.getNPCs().get(i));
					if (i < r.getNPCs().size() - 2) {
						System.out.print(", ");
					} else if (i == r.getNPCs().size() - 2) {
						System.out.print(" and ");
					}
				}
				System.out.println(" standing nearby.");
			}
		} else {
			System.out.println("You look around the area and don't see any NPCs or items on the floor.");
		}
	}

	/**
	 * Find the cardinal direction (north, south, east, west) from the aliases
	 * that lead to the destination room
	 */
	private String findCardinalDirection(java.util.Map<String, Room> neighbors, Room destination) {
		String[] cardinals = {"north", "south", "east", "west"};
		for (String key : neighbors.keySet()) {
			if (neighbors.get(key) == destination) {
				for (String cardinal : cardinals) {
					if (key.equalsIgnoreCase(cardinal)) {
						return cardinal;
					}
				}
			}
		}
		return null;
	}
}	