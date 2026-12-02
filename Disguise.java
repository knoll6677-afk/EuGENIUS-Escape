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
    public Disguise()
    {
        setDisguise("disguise1.png");
    }
    public Disguise(String startingImage, DisguiseTutorial tutorial)
    {
        this.tutorial = tutorial;
        setDisguise(startingImage);
    }
    public void act()
    {
        if(Greenfoot.isKeyDown("space"))
        {
            changeDisguise();
            Greenfoot.delay(10);
        }
    }
    public void setDisguise(String imageName)
    {
        currentDisguise = imageName;

        GreenfootImage image = new GreenfootImage(imageName);
        image.scale(image.getWidth() * 2, image.getHeight() * 2);

        setImage(image);
    }
    public void changeDisguise()
    {
        if (currentDisguise.equals("disguise1.png"))
        {
            setDisguise("disguise2.png");
        }
        else
        {
            setDisguise("disguise1.png");
        }
        
        if (tutorial != null)
        {
            if (currentDisguise.equals("disguise1.png"))
            {
                tutorial.updateTutorial(1);
            }
            else
            {
                tutorial.updateTutorial(2);
            }
        }
    }
    public String getDisguiseType()
    {
        return currentDisguise;
    }
}
