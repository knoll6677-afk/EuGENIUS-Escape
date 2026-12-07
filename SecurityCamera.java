import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class SecurityCamera here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SecurityCamera extends Actor
{
    
    private int cameraStateTimer = 250;
    private int defaultTimer = 250;
    private int scanDuration = 70;
    private static boolean isScanning;
    
    private static GreenfootSound scanning = new GreenfootSound("scan.mp3");
    private GreenfootImage image = new GreenfootImage("camera.png");
    private GreenfootImage redCam = new GreenfootImage("camera_red.png");
    private int width = (int)(image.getWidth() * 0.08);
    private int height = (int)(image.getWidth() * 0.08);
    
    public SecurityCamera(String start) {
        image.scale(width, height);
        redCam.scale(width, height);
        setImage(image);
    }
    
    /**
     * Act - do whatever the SecurityCamera wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public void act()
    {
        scan();
    }
    
    public void scan() {
        cameraStateTimer--;
        if (cameraStateTimer <= 0) {
            cameraStateTimer = defaultTimer;
        }
        if (cameraStateTimer <= scanDuration) {
            setImage(redCam);
            scanning.playLoop();
            if (cameraStateTimer <= 40) {
                if (Eugene.getHasMoved()) {
                    scanning.stop();
                    Stages.stop_music();
                    Hilly.stopAlarm();
                    GameWorld.triggerGameOver();
                    Greenfoot.playSound("explosion.mp3");
                }
            }
        } else {
            setImage(image);
            scanning.stop();
        }
    }
    
    public static boolean getIsScanning() {
        return isScanning;
    }
}
