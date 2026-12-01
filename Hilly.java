import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Hilly here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Hilly extends Actor
{
    private int cameraStateTimer = 100;
    private int defaultTimer = 100;
    private static boolean scan;
    private GreenfootSound alarmSound;
    GreenfootImage hilly = new GreenfootImage("hilly3.png");
    GreenfootImage hillyTurn = new GreenfootImage("hilly3 copy.png");
    private int width = (int)(hilly.getWidth() * 0.25);
    private int height = (int)(hilly.getWidth() * 0.25);
    private int eugeneX;
    private int eugeneY;
    private boolean set = true;
    private World world;
    private SecurityCamera camera;
    
    /**
     * Act - do whatever the Hilly wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public Hilly()
    {
        GreenfootImage image = hilly;
        image.scale(width, height);
        setImage(image);
        alarmSound = new GreenfootSound("alarm.wav");
        
    }
    public void act()
    {
        if (set) {
            world = getWorld();
            camera = world.getObjects(SecurityCamera.class).get(0);
            set = false;
        }
        checkProximity();
        cameraStateTimer--;
        if (cameraStateTimer <= 0)
        {
            cameraStateTimer = defaultTimer;
        }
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
}
