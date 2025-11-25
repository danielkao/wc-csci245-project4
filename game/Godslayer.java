package game;

/**
 * Godslayer - The final boss NPC
 * A powerful enemy that terrorized the town
 */
public class Godslayer extends NPC {

	// Extra attributes for the Godslayer NPC as it has functionalities that regular NPCs do not have
	private int health;
	private boolean defeated;

	/**
	 * Constructor for Godslayer NPC, utilizes NPC's contructor via super() call
	 * Initializes the boss with 100 health
	 */
	public Godslayer() {
		super(
			"The Godslayer",
			"A towering figure clad in dark armor, wielding a massive claymore. " +
			"This is the monster who terrorized the town and drove everyone into hiding. " +
			"His eyes glow with malevolent power as he notices your presence.\n\n" +
			"\"Another fool comes to challenge me? You'll meet the same fate as all who opposed me!\"",
			"fearsome warrior radiating dark energy",
			null,  // no item to give
			null   // doesn't want anything from the player
		);
		this.health = 100;
		this.defeated = false;
	}

	/**
	 * Get the Godslayer's current health
	 * @return The current health points
	 */
	public int getHealth() {
		return health;
	}

	/**
	 * Deal damage to the Godslayer
	 * @param damage The amount of damage to deal
	 */
	public void takeDamage(int damage) {
		health -= damage;
		if (health <= 0) {
			health = 0;
			defeated = true;
		}
	}

	/**
	 * Check if the Godslayer has been defeated
	 * @return true if defeated, false otherwise
	 */
	public boolean isDefeated() {
		return defeated;
	}

	/**
	 * Not used.
	 */
	@Override
	public void interact() {
	}
}
