import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Hilly here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Hilly extends Actor
{
    private int cameraStateTimer;
    private boolean isScanning;
    private int scanDuration;
    private GreenfootSound alarmSound;
    GreenfootImage hilly = new GreenfootImage("hilly3.png");
    private int eugeneX;
    private int eugeneY;
    
    /**
     * Act - do whatever the Hilly wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public Hilly()
    {
        GreenfootImage image = hilly;
        int newWidth = (int)(image.getWidth() * 0.15);
        int newHeight = (int)(image.getHeight() * 0.15);
        image.scale(newWidth, newHeight);
        setImage(image);
    }
    public void act()
    {
        // Add your action code here.
    }
    
    public void scanForMovement() {
        
    }
    
    public void toggleCameras(boolean isScanning) {
        
    }
}
