package game;

import java.util.*;

public class Fight implements Command {

	private String targetName;
	private Random random;
	private Scanner scanner;

	/**
	 * Constructor for Fight command
	 * Initializes random number generator and scanner
	 */
	public Fight() {
		random = new Random();
		scanner = new Scanner(System.in);
	}

	@Override
	public String getCommand() {
		return "fight";
	}

	/**
	 * Parse the input to extract the target name
	 * @param words The command input split into words
	 */
	@Override
	public void parseInput(String[] words) {
		if (words.length > 1) {
			// Join all words after "fight" to handle multi-word NPC names
			targetName = "";
			for (int i = 1; i < words.length; i++) {
				if (i > 1) targetName += " ";
				targetName += words[i];
			}
			targetName = targetName.toLowerCase();
		} else {
			targetName = null;
		}
	}

	/**
	 * Executes the fight command. Initiates math-based combat with an NPC.
	 */
	@Override
	public void doCommand(Room r, Game g) {
		if (targetName == null || targetName.isEmpty()) {
			System.out.println("Who do you want to fight?");
			return;
		}

		// Find the target NPC in the room
		NPC target = null;
		for (NPC npc : r.getNPCs()) {
			if (npc.getName().toLowerCase().contains(targetName) ||
			    npc.toString().toLowerCase().contains(targetName)) {
				target = npc;
				break;
			}
		}

		if (target == null) {
			System.out.println("There's no one here by that name to fight.");
			return;
		}

		// Check if target is the Godslayer
		if (!(target instanceof Godslayer)) {
			System.out.println("You can't fight " + target.getName() + "! They're innocent.");
			return;
		}

		Godslayer boss = (Godslayer) target;

		// Check equipment requirements before combat
		if (!checkEquipmentRequirements(g)) {
			return; // Game ends in checkEquipmentRequirements if requirements not met
		}

		// Calculate damage based on equipped items
		int playerDamage = calculatePlayerDamage(g);

		// Start combat
		System.out.print("\033[H\033[2J"); // Took this from Google, just needed it to clear the terminal.
		System.out.flush(); // Same as above.
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// It made me do this to be able to use sleep().
		}
		try {
			printTitle();
		} catch (InterruptedException e){
			// It made me do this to be able to use sleep().
		}
		System.out.println("==================================================");
		System.out.println("Answer math problems to attack!");
		System.out.println("Correct answer = You deal " + playerDamage + " damage");
		System.out.println("Wrong answer = You take 15 damage");
		System.out.println("==================================================\n");

		// Combat loop
		int i = 1; // Local variable to count fight rounds
		while (!boss.isDefeated() && g.getPlayerHealth() > 0) {
			System.out.println("Your Health: " + g.getPlayerHealth() + " | Godslayer's Health: " + boss.getHealth());
			System.out.println();

			// Generate math problem
			MathProblem problem = generateMathProblem();
			System.out.println("Round " + i + ": " + problem.question);
			System.out.print("Your answer: ");

			int playerAnswer;
			try {
				playerAnswer = scanner.nextInt();
				scanner.nextLine(); // consume newline
			} catch (Exception e) {
				scanner.nextLine(); // clear invalid input
				System.out.println("Invalid input! That counts as a wrong answer!");
				playerAnswer = 100000000; // impossible answer
			}

			System.out.println();

			// Check answer
			if (playerAnswer == problem.answer) {
				System.out.println("CORRECT! Your strike to the Godslayer dealt " + playerDamage + " damage!");
				boss.takeDamage(playerDamage);
			} else {
				System.out.println("WRONG! The correct answer was " + problem.answer);
				System.out.println("OUCH! The Godslayer strikes you for 15 damage!");
				g.takeDamage(15);
			}

			System.out.println();

			// Check if battle is over
			if (boss.isDefeated()) {
				System.out.println("==================================================");
				System.out.println("VICTORY! You have defeated the Godslayer!");
				System.out.println("==================================================");
				System.out.println("The dark castle begins to crumble as the Godslayer falls.");
				System.out.println("The town is finally safe from his terror!");
				System.out.println("The villagers will forever remember you as their hero!");
				System.out.println();
				g.finishGame();
				return;
			}

			if (g.getPlayerHealth() <= 0) {
				System.out.println("==================================================");
				System.out.println("DEFEAT! You have been slain by the Godslayer...");
				System.out.println("==================================================");
				System.out.println("The world grows dark as you fall...");
				g.finishGame();
				return;
			}

			// Small pause between rounds
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// ignore
			}
			i++;
		}
	}

	/**
	 * Check if player has required equipment to fight the Godslayer.
	 * Requires: Ancient Sword (mandatory) and at least 2 pieces of armor.
	 * @return true if requirements met, false otherwise (and ends game)
	 */
	private boolean checkEquipmentRequirements(Game g) {
		boolean hasSword = false;
		int armorCount = 0;

		// Check if sword is in inventory
		for (Item item : g.getInventory()) {
			if (item instanceof Sword) {
				hasSword = true;
				break;
			}
		}

		// Count equipped armor items
		for (Item item : g.getEquippedItems()) {
			if (item instanceof Armor || item instanceof Boots || item instanceof Cloak) {
				armorCount++;
			}
		}

		// Check for sword requirement
		if (!hasSword) {
			System.out.println("\n==================================================");
			System.out.println("INSTANT DEFEAT! U SUCK");
			System.out.println("==================================================");
			System.out.println("You charge at the Godslayer unarmed!");
			System.out.println("The Godslayer laughs mockingly and strikes you down with a single blow.");
			System.out.println("\n\"Whimsical and foolish mortal! Did you really think you could defeat me without a weapon?\"");
			System.out.println("\nYou needed the Ancient Sword to stand a chance...");
			System.out.println("\nGAME OVER");
			System.out.println("==================================================\n");
			g.finishGame();
			return false;
		}

		// Check for armor requirement (at least 2 pieces)
		if (armorCount < 2) {
			System.out.println("\n==================================================");
			System.out.println("INSTANT DEFEAT! WHAT ARE YOU DOING BOZO????");
			System.out.println("==================================================");
			System.out.println("You face the Godslayer with insufficient protection!");
			System.out.println("The Godslayer's first strike shatters your bones and you fall to the ground lifelessly.");
			System.out.println("\n\"You dare face me without proper armor? Pathetic!\"");
			System.out.println("The Godslayer spits on your corpse and calls you a noob.");
			System.out.println("\nYou needed at least 2 pieces of armor to survive...");
			System.out.println("You had only " + armorCount + " piece(s) equipped.");
			System.out.println("\nGAME OVER");
			System.out.println("==================================================\n");
			g.finishGame();
			return false;
		}

		return true;
	}

	/**
	 * Calculate player damage based on equipped items
	 */
	private int calculatePlayerDamage(Game g) {
		int baseDamage = 10;
		int bonusDamage = 0;

		for (Item item : g.getEquippedItems()) {
			if (item instanceof Sword) {
				bonusDamage += 15; // Sword adds significant damage
			} else if (item instanceof Armor) {
				bonusDamage += 3; // Armor adds small damage bonus
			} else if (item instanceof Boots) {
				bonusDamage += 2; // Boots add agility damage
			} else if (item instanceof Cloak) {
				bonusDamage += 5; // Magical cloak adds damage
			}
		}

		return baseDamage + bonusDamage;
	}

	/**
	 * Generate a random math problem based on difficulty
	 * @return A MathProblem with a question and answer
	 */
	private MathProblem generateMathProblem() {
		int difficulty = random.nextInt(5); // 0-4 for different types

		switch (difficulty) {
			case 0: // Addition
				int a1 = random.nextInt(50) + 10;
				int b1 = random.nextInt(50) + 10;
				return new MathProblem(a1 + " + " + b1 + " = ?", a1 + b1);

			case 1: // Subtraction
				int a2 = random.nextInt(50) + 30;
				int b2 = random.nextInt(30) + 1;
				return new MathProblem(a2 + " - " + b2 + " = ?", a2 - b2);

			case 2: // Multiplication
				int a3 = random.nextInt(12) + 2;
				int b3 = random.nextInt(12) + 2;
				return new MathProblem(a3 + " * " + b3 + " = ?", a3 * b3);

			case 3: // Division
				int divisor = random.nextInt(10) + 2;
				int quotient = random.nextInt(15) + 2;
				int dividend = divisor * quotient;
				return new MathProblem(dividend + " / " + divisor + " = ?", quotient);
			case 4: // Exponents
				int coefficient = random.nextInt(11) + 1;
				int power = random.nextInt(3);
				return new MathProblem(coefficient + " ^ " + power + " = ?", (int)Math.pow(coefficient, power));

			default:
				return new MathProblem("2 + 2 = ?", 4);
		}
	}

	/**
	 * Print the boss fight ASCII art title
	 * @throws InterruptedException if thread sleep is interrupted
	 */
	private void printTitle() throws InterruptedException{
		String title[] = {
			"░████████     ░██████     ░██████     ░██████      ░██████████░██████  ░██████  ░██     ░██ ░██████████",
			"░██    ░██   ░██   ░██   ░██   ░██   ░██   ░██     ░██          ░██   ░██   ░██ ░██     ░██     ░██    ",
			"░██    ░██  ░██     ░██ ░██         ░██            ░██          ░██  ░██        ░██     ░██     ░██    ",
			"░████████   ░██     ░██  ░████████   ░████████     ░█████████   ░██  ░██  █████ ░██████████     ░██    ",
			"░██     ░██ ░██     ░██         ░██         ░██    ░██          ░██  ░██     ██ ░██     ░██     ░██    ",
			"░██     ░██  ░██   ░██   ░██   ░██   ░██   ░██     ░██          ░██   ░██  ░███ ░██     ░██     ░██    ",
			"░█████████    ░██████     ░██████     ░██████      ░██        ░██████  ░█████░█ ░██     ░██     ░██    ",
			"				T H E   G O D S L A Y E R   A W A I T S									"
		};

		for (String line : title) {
			System.out.println(line);
			Thread.sleep(100);
		}
	}

	/**
	 * Nested class to represent a math problem with a question and answer
	 */
	private class MathProblem {
		String question;
		int answer;

		/**
		 * Constructor for MathProblem
		 * @param question The math problem question
		 * @param answer The correct answer to the problem
		 */
		MathProblem(String question, int answer) {
			this.question = question;
			this.answer = answer;
		}
	}
}
