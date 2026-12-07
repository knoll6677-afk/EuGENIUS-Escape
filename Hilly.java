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
    private int animTimer = 0;
    private int eugeneX;
    private int eugeneY;
    private static boolean scan;
    private boolean set = true;
    
    private static GreenfootSound alarmSound;
    private GreenfootImage hilly = new GreenfootImage("hilly3.png");
    private GreenfootImage hillyTurn = new GreenfootImage("hilly3 copy.png");
    private int width = (int)(hilly.getWidth() * 0.25);
    private int height = (int)(hilly.getWidth() * 0.25);
    
    private World world;
    private SecurityCamera camera;
    
    public Hilly()
    {
        hilly.scale(width, height);
        hillyTurn.scale(width, height);
        setImage(hilly);
        alarmSound = new GreenfootSound("alarm.wav");
    }
    
    /**
     * Act - do whatever the Hilly wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public void act()
    {
        animTimer++;
        if(animTimer >= 30)
        {
            if(getImage() == hilly)
            {
                setImage(hillyTurn);
            }
            else
            {
                setImage(hilly);
            }
            animTimer = 0;
        }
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
        if(!getObjectsInRange(150, Eugene.class).isEmpty() && getWorld() instanceof Stage3)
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
    
    public static void stopAlarm()
    {
        alarmSound.stop();
    }
}
