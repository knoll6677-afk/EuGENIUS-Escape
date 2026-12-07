import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Stage1Msg here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Stage1Msg extends GameWorld
{

    /**
     * Constructor for objects of class Stage1Msg.
     * 
     */
    
    public Stage1Msg()
    {
        GreenfootImage bg = new GreenfootImage("stage1msg.png");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);        
        
        Button start_button = new Button("next1");
        addObject(start_button, 120, 650);
    }
}
