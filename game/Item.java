package game;

public interface Item {
	
	/**
	 * Method to get the description of the item
	 * @return The description of the item.
	 */
	public String description();
	
	/**
	 * Method to use the item
	 */
	public void use();
}