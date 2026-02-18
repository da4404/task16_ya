package com.example.task16_ya;

import java.util.ArrayList;

/**
 * Represents a costume with its properties and accessories.
 * @author darya_ofek
 * @version 1.0
 * @since 18.2.2026
 */
public class Costume
{
    private String name;
    private String category;
    private int level;
    private int image;
    private ArrayList<String> accessories;

    /**
     * Constructor for the Costume class.
     * @param name The name of the costume.
     * @param category The category of the costume.
     * @param level The difficulty level or rarity of the costume.
     * @param image The resource ID of the costume's image.
     * @param accessories A list of accessories associated with the costume.
     */
    public Costume(String name, String category, int level, int image, ArrayList<String> accessories) {
        this.name = name;
        this.category = category;
        this.level = level;
        this.image = image;
        this.accessories = accessories;
    }

    /**
     * Gets the name of the costume.
     * @return The name of the costume.
     */
    public String getName()
    {
        return name;
    }

    /**
     * Gets the category of the costume.
     * @return The category of the costume.
     */
    public String getCategory() {
        return category;
    }

    /**
     * Gets the level of the costume.
     * @return The level of the costume.
     */
    public int getLevel() {
        return level;
    }

    /**
     * Gets the image resource ID of the costume.
     * @return The image resource ID.
     */
    public int getImage() {
        return image;
    }

    /**
     * Gets the list of accessories for the costume.
     * @return An ArrayList of accessories.
     */
    public ArrayList<String> getAccessories() {
        return accessories;
    }

    /**
     * Formats the accessories list into a single string.
     * @return A string representing all accessories, each on a new line starting with a dash.
     */
    public String getAccessoriesString() {
        StringBuilder sb = new StringBuilder();
        for (String item : accessories) {
            sb.append("- ").append(item).append("\n");
        }
        return sb.toString();
    }
}
