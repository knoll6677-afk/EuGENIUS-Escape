import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Stages here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Stages extends GameWorld
{
    
    private HeartDisplay lives;
    private static GreenfootSound bgMusic = new GreenfootSound("idol_real.wav");
    
    /**
     * Constructor for objects of class Stages.
     * 
     */
    
    public Stages()
    {
        bgMusic.setVolume(20);
        lives = new HeartDisplay();
        addObject(lives, 150, 75);
    }
    
    public void act() {
        super.act();
        if (GameWorld.getHearts() != 0) {
            lives.updateDisplay(GameWorld.getHearts());
        } else {
            stop_music();
            triggerGameOver();
            Greenfoot.delay(3);
            Greenfoot.playSound("explosion.mp3");
        }
    }
    
    public static void start_music()
    {
        bgMusic.playLoop();
    }
    
    public static void stop_music()
    {
        bgMusic.stop();
    }
}
