import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class SecurityCamera here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SecurityCamera extends Actor
{
    private int cameraStateTimer = 200;
    private int defaultTimer = 50;
    private static boolean isScanning;
    private int scanDuration = 50;
    GreenfootImage image = new GreenfootImage("camera.png");
    GreenfootImage redCam = new GreenfootImage("camera_red.png");
    private int width = (int)(image.getWidth() * 0.08);
    private int height = (int)(image.getWidth() * 0.08);
    
    /**
     * Act - do whatever the SecurityCamera wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public SecurityCamera(String start) {
        image.scale(width, height);
        redCam.scale(width, height);
        setImage(image);
    }
    
    public void act()
    {
        scan();
    }
    
    public void scan() {
        cameraStateTimer--;
        if (cameraStateTimer <= 0)
        {
            cameraStateTimer = defaultTimer;
            setImage(image);
        }
        if (cameraStateTimer <= 50 && cameraStateTimer > 0)
        {
            //scanDuration--;
            for (int i = 0; i < scanDuration; i++) {
                setImage(redCam);
                if (Eugene.getHasMoved()) {
                    GameWorld.triggerGameOver();
                }
            }
        }
    }
    
    public static boolean getIsScanning() {
        return isScanning;
    }
}
