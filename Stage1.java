import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Stage1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Stage1 extends Stages
{

    /**
     * Constructor for objects of class Stage1.
     * 
     */
    public Stage1()
    {    
        GreenfootImage bg = new GreenfootImage("concert_hall.jpg");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);
        
        spawnPlayer();
        
        //add collisions for the items in the image
        addObject(new Wall(90, 75), 395, 366);
        addObject(new Wall(90, 100), 604, 351);
        addObject(new Wall(175, 150), 168, 483);
        addObject(new Wall(175, 150), 824, 480);
        addObject(new Wall(1500, 100), 512, 170);
        addObject(new Wall(90, 100), 957, 210);
        addObject(new Wall(90, 100), 48, 210);
        addObject(new Wall(35, 85), 391, 230);
        addObject(new Wall(35, 85), 611, 247);
        addObject(new Wall(40, 50), 455, 430);
        
        //add objects
    }
}
