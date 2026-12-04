import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class DisguiseTutorial here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class DisguiseTutorial extends Actor
{
    /**
     * Act - do whatever the DisguiseTutorial wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    private int timer = 250;
    
    public DisguiseTutorial(int version)
    {
        updateTutorial(version);
    }
    
    public void updateTutorial(int version)
    {
        if (version == 1)
        {
            GreenfootImage image = new GreenfootImage(400, 100);
            image.setColor(new Color(45, 43, 105));
            image.fill();
            image.setColor(Color.WHITE);
            image.drawLine(350, 45, 395, 45);
            image.drawLine(395, 45, 385, 35);
            image.drawLine(395, 45, 385, 55);
            image.setFont(new Font("Verdana", true, false, 22));
            image.drawString("Gives you an extra heart!", 5, 55);
            setImage(image);
        }
        else
        {
            GreenfootImage image = new GreenfootImage(400, 100);
            image.setColor(new Color(45, 43, 105));
            image.fill();
            image.setColor(Color.WHITE);
            image.drawLine(350, 45, 395, 45);
            image.drawLine(395, 45, 385, 35);
            image.drawLine(395, 45, 385, 55);
            image.setFont(new Font("Verdana", true, false, 17));
            image.drawString("Extra speed. Press space to change.", 5, 55);
            setImage(image);            
        }
    }
    public void act()
    {
        timer--;
        
        if (timer <= 0)
        {
            getWorld().removeObject(this);
        }
    }
}
