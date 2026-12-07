import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class SecretMsg here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SecretMsg extends GameWorld
{

    /**
     * Constructor for objects of class SecretMsg.
     * 
     */
    
    public SecretMsg() {
        GreenfootImage bg = new GreenfootImage("secretmsg.png");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);        
        
        Button start_button = new Button("next4");
        addObject(start_button, 120, 650);
    }
}
