import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MainMenu here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MainMenu extends GameWorld
{
    private static GreenfootSound bgMusic = new GreenfootSound("main_menu_real.wav");
    /**
     * Constructor for objects of class MainMenu.
     * 
     */
    public MainMenu()
    {
        GreenfootImage bg = new GreenfootImage("main_menu.png");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);
        bgMusic.setVolume(20);
        
        Button start_button = new Button("new_game");
        addObject(start_button, 498, 391);
        Button exit_button = new Button("exit");
        addObject(exit_button, 498, 465);
        Button controls_button = new Button("controls");
        addObject(controls_button, 498, 539);
    }
    
    public void started()
    {
        bgMusic.stop();
        bgMusic.playLoop();
    }
    
    public static void stop_music()
    {
        bgMusic.stop();
    }
    
    public void act()
    {
        if (!bgMusic.isPlaying() && numberOfObjects() == 3)
        { 
            bgMusic.play();
        }
    }
    
    public void stopped()
    {
        bgMusic.stop();
    }
}
