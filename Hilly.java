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
        int newWidth = (int)(image.getWidth() * 0.2);
        int newHeight = (int)(image.getHeight() * 0.2);
        image.scale(newWidth, newHeight);
        setImage(image);
        alarmSound = new GreenfootSound("alarm.wav");
    }
    public void act()
    {
        checkProximity();
    }
    private void checkProximity() {
        if(!getObjectsInRange(150, Eugene.class).isEmpty())
        {
            if(!alarmSound.isPlaying())
            {
                alarmSound.playLoop();
            }
        }
        else 
        {
            if(alarmSound.isPlaying())
            {
                alarmSound.stop();
            }
        }
    }
    public void scanForMovement() {
        
    }
    
    public void toggleCameras(boolean isScanning) {
        
    }
}
