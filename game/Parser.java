package game;

/**
 * Parser.java
 *
 * Class to interpret the user's commands
 *
 * @author Thomas VanDrunen
 * Wheaton College, CS 245, Spring 2007
 * Lab 5
 * Feb 8, 2007
 */

import java.io.InputStream;
import java.util.*;
public class Parser {

	
	private HashMap<String, Command> commands;
    /**
     * For user input from the keyboard.
     */
    private Scanner keyboard;

    /**
     * Plain constructor
     */
    public Parser(InputStream in) {
        keyboard = new Scanner(in);
        this.commands = new HashMap<>();
        commands.put("help", new Help());
        commands.put("look", new Look());
        commands.put("explore", new Look());
        commands.put("search", new Look());
        commands.put("quit", new Quit());
        commands.put("go", new Move());
        commands.put("back", new Back());
        commands.put("take", new Take());
        commands.put("get", new Take());
        commands.put("grab", new Take());
        commands.put("pick", new Take());
        commands.put("pick up", new Take());
        commands.put("snatch up the", new Take());  // Two-word command
        commands.put("use", new Use());
        commands.put("dig", new Use());
        commands.put("talk", new Talk());
        commands.put("speak", new Talk());
        commands.put("chat", new Talk());
        commands.put("trade", new Trade());
        commands.put("give", new Trade());
        commands.put("exchange", new Trade());
        commands.put("inventory", new Inventory());
        commands.put("inv", new Inventory());
        commands.put("i", new Inventory());
        commands.put("wear", new Wear());
        commands.put("equip", new Wear());
        commands.put("fight", new Fight());
        commands.put("attack", new Fight());
        commands.put("battle", new Fight());
    }

    /**
     * Let the user make one "turn" at this game.
     * Give the user a description of the room, prompt for
     * a command, and interpret the command.
     * @param game A reference to the object representing the game.
     */
    public void executeTurn(Game game) {
        // The room that the user is in.
        Room room = game.getCurrentRoom();

        System.out.print("Enter command--> ");
        String input = keyboard.nextLine().toLowerCase().trim();  // user's input

        // Split the input into words
        String[] words = input.split("\\s+");

        Command cmd = null;
        String[] cmdArgs = null;

        // Check for multi-word commands first by iterating through HashMap keys
        for (String commandKey : commands.keySet()) {
            if (commandKey.contains(" ") && input.startsWith(commandKey)) {
                cmd = commands.get(commandKey);
                // Create args array with the multi-word command as first element
                String remainder = input.substring(commandKey.length()).trim();
                if (remainder.isEmpty()) {
                    cmdArgs = new String[]{commandKey};
                } else {
                    String[] remainingWords = remainder.split("\\s+");
                    cmdArgs = new String[remainingWords.length + 1];
                    cmdArgs[0] = commandKey;
                    System.arraycopy(remainingWords, 0, cmdArgs, 1, remainingWords.length);
                }
                break;
            }
        }

        // If no multi-word command found, check single-word commands
        if (cmd == null && words.length > 0 && commands.containsKey(words[0])) {
            cmd = commands.get(words[0]);
            cmdArgs = words;
        }

        // If we found a command, execute it
        if (cmd != null) {
            // Let the command parse its own input
            cmd.parseInput(cmdArgs);

            // Execute the command
            cmd.doCommand(room, game);
        }
        // Check if it's a direct location name (backwards compatibility)
        else if (room.getNeighbor(input) != null) {
            Room next = room.getNeighbor(input);
            game.setCurrentRoom(next);
            System.out.println("You go to " + next.getName() + ".");
        }
        else {
            System.out.println("I do not know how to " + input + ".");
        }
    }


}
