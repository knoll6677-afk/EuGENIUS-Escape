import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Anning here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Anning extends Actor
{
    /**
     * Act - do whatever the Anning wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
<<<<<<< HEAD
    private int fireCooldown = 70;
    private int maxCooldown = 70;
    
=======
    private int fireCooldown = 50;
    private int maxCooldown = 50;
    GreenfootImage anning = new GreenfootImage("anning.png");
    GreenfootImage anningTurn = new GreenfootImage("anning copy.png");
    int newWidth = (int)(anning.getWidth() * 5);
    int newHeight = (int)(anning.getHeight() * 5);
    private int animTimer = 0;
>>>>>>> 7e8c27009ab305fef838dae90e5836b2c48f72b0
    public Anning()
    {
        anning.scale(newWidth, newHeight);
        anningTurn.scale(newWidth, newHeight);
        setImage(anning);
    }
    
    public void act()
    {
        animTimer++;
        if(animTimer >= 45)
        {
            if(getImage() == anning)
            {
                setImage(anningTurn);
            }
            else
            {
                setImage(anning);
            }
            animTimer = 0;
        }
        fireCooldown--;
        
        if (fireCooldown <= 0)
        {
            fireAtEugene();
            fireCooldown = maxCooldown;
        }
    }
    
    private void fireAtEugene()
    {
        World world = getWorld();
        
        Actor eugene = world.getObjects(Eugene.class).get(0);
        
        int eugeneX = Eugene.getPlayerX();
        int eugeneY = Eugene.getPlayerY();
        
        int angle = (int) Math.toDegrees(Math.atan2(eugeneY - getY(), eugeneX - getX()));
        
        ThumbsDown projectile = new ThumbsDown();
        
        projectile.setRotation(angle);
        
        world.addObject(projectile, getX(), getY());
    }
}
