import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class disguise here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Disguise extends Actor
{
    
    private boolean canSwitch; 
    private boolean spaceWasDown;
    private boolean isPickup;
    private String currentDisguise;
    private DisguiseTutorial tutorial;
    
    /**
     * Act - do whatever the disguise wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public Disguise(String startingImage, DisguiseTutorial tutorial)
    {
        this.tutorial = tutorial;
        setDisguise(startingImage);
    }
    
    public void setDisguise(String imageName)
    {
        currentDisguise = imageName;
        GreenfootImage image = new GreenfootImage(imageName);
        image.scale(image.getWidth() * 2, image.getHeight() * 2);
        setImage(image);
    }
    
    public String getDisguiseType()
    {
        return currentDisguise;
    }
}
