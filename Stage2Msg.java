import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Stage2Msg here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Stage2Msg extends GameWorld
{

    /**
     * Constructor for objects of class Stage2Msg.
     * 
     */
    
    public Stage2Msg()
    {
        GreenfootImage bg = new GreenfootImage("stage2msg.png");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);        
        
        Button start_button = new Button("next2");
        addObject(start_button, 120, 650);
    }
}
