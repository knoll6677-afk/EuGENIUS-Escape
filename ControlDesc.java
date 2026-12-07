import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ControlDesc here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ControlDesc extends GameWorld
{

    /**
     * Constructor for objects of class ControlDesc.
     * 
     */
    public ControlDesc()
    {
        GreenfootImage bg = new GreenfootImage("controls2.png");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);        
        
        Button start_button = new Button("return");
        addObject(start_button, 120, 650);
    }
}
