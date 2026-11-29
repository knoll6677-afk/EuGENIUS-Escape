import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class GameOver here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class GameOver extends GameWorld
{
    /**
     * Constructor for objects of class GameOver.
     * 
     */
    public GameOver()
    {
        GreenfootImage bg = new GreenfootImage("014.png");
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
            //bgMusic.stop();
            Greenfoot.setWorld(new MainMenu());
        }
    }
}
