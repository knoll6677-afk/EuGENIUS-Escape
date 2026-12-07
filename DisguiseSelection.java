import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class DisguiseSelection here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class DisguiseSelection extends GameWorld
{

    /**
     * Constructor for objects of class DisguiseSelection.
     * 
     */
    
    public DisguiseSelection()
    {
        GreenfootImage bg = new GreenfootImage("disguiseselection.png");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);
        
        if (Eugene.getLevel() == 2)
        {
            addObject(new Button("choose1"), 258, 604);
            addObject(new Button("choose2"), 736, 604);
        }
        
        else if (Eugene.getLevel() == 3)
        {
            addObject(new Button("choose3"), 258, 604);
            addObject(new Button("choose4"), 736, 604);
        }
    }
}
