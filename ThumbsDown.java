import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ThumbsDown here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ThumbsDown extends Actor
{
    
    private int speed = 5; 

    public ThumbsDown()
    {
        GreenfootImage image = new GreenfootImage("thumbs_down.png");
        setImage(image);
    }
    
    /**
     * Act - do whatever the ThumbsDown wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public void act()
    {
        checkCollisions();
        move(speed);
        
        if (getWorld() != null && isAtEdge())
        {
            getWorld().removeObject(this);
        }
    }
    
    private void checkCollisions()
    {
        if (getOneIntersectingObject(Eugene.class) != null)
        {
            getWorld().removeObject(this);
            GameWorld.loseHearts();
        }
    }
}
