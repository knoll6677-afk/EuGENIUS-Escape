import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Wall here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Wall extends Actor
{
    
    public Wall(int width, int height) 
    {
        setSize(width, height);
    }
      
    public void setSize(int width, int height)
    {
        GreenfootImage img = new GreenfootImage(width, height);
        img.setTransparency(0);
        img.fill();
        
        setImage(img);
    }
    
    /*
    public void act()
    {
        if (Greenfoot.mouseClicked(this))
        {
            getWorld().addObject(new Wall(getImage().getWidth(), getImage().getHeight()), getX() + 10, getY());
        }
    }
    */
}
