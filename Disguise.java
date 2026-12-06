import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class disguise here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Disguise extends Actor
{
    /**
     * Act - do whatever the disguise wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private String currentDisguise;
    private DisguiseTutorial tutorial;
    private boolean canSwitch; 
    private boolean spaceWasDown;
    private boolean isPickup;
    public Disguise(String startingImage, DisguiseTutorial tutorial)
    {
        this.tutorial = tutorial;
        setDisguise(startingImage);
    }
    public void setDisguise(String imageName)
    {
        currentDisguise = imageName;

        GreenfootImage image = new GreenfootImage(imageName);
        if (currentDisguise.equals("disguise1.png"))
        {
            image.scale(image.getWidth() * 2, image.getHeight() * 2);
        }
        else
        {
            image.scale((int) (image.getWidth() * 1.5), (int) (image.getHeight() * 1.5));
        }

        setImage(image);
    }
    public String getDisguiseType()
    {
        return currentDisguise;
    }
}
