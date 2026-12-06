import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Door here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Door extends Actor
{
    private static int x;
    private static int y;
    private static int width;
    private static int height;
    private GreenfootImage image = new GreenfootImage("whiteDoor.png");
    private boolean set;
    /**
     * Act - do whatever the Door wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public Door() {
        //GreenfootImage image = new GreenfootImage("whiteDoor.png");
        width = image.getWidth()/10;
        height = image.getHeight()/10;
        image.scale(width, height);
        setImage(image);
    }
    
    public void act()
    {
        if (set) {
            set = false;
            x = getX();
            y = getY();
        }
    }
    
    public static int getDoorX() {
        return x;
    }
    
    public static int getDoorY() {
        return y;
    }
    
    public static int getDoorWidth() {
        return width;
    }
}
