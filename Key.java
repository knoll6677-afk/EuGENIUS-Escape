import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class key here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Key extends Actor
{
    
    private GreenfootImage key = new GreenfootImage("key.png");
    
    public Key()
    {
        GreenfootImage image = key;
        image.scale(image.getWidth()/2, image.getHeight()/2);
        setImage(image);
        GameWorld.setHasKey(false);
    }
    
    /**
     * Act - do whatever the key wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public void act()
    {
        checkCollisions();
    }
    
    public void checkCollisions() {
        if (getObjectsInRange(15, Eugene.class).size()>0) {
            getWorld().removeObject(this);
            Greenfoot.playSound("key_sound.wav");
            GameWorld.setHasKey(true);
        }
    }
}
