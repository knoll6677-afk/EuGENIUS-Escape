import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Win here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Win extends GameWorld
{
    /**
     * Constructor for objects of class Win.
     * 
     */
    public Win()
    {
        GreenfootImage bg = new GreenfootImage("win3.png");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);
    }
    
    public void act()
    {
        inputAction();
    }
    
    public void inputAction()
    {
        if (Greenfoot.isKeyDown("space"))
        {
            Greenfoot.setWorld(new MainMenu());
        }
    }
}
