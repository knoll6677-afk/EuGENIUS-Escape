import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Stages here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Stages extends GameWorld
{

    /**
     * Constructor for objects of class Stages.
     * 
     */
    private static GreenfootSound bgMusic = new GreenfootSound("idol.mp3");
    public Stages()
    {
        bgMusic.setVolume(20);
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
