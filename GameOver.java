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
        addObject(new Button("return"), 502, 609);
    }
}
