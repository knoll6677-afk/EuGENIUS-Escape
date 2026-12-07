import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Stage3Warning here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Stage3Msg extends GameWorld
{

    /**
     * Constructor for objects of class Stage3Warning.
     * 
     */
    
    public Stage3Msg()
    {
        GreenfootImage bg = new GreenfootImage("stage3msg.png");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);        
        
        Button start_button = new Button("next3");
        addObject(start_button, 120, 650);
    }
}
