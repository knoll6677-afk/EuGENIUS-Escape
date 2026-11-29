import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MainMenu here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MainMenu extends GameWorld
{
    private static GreenfootSound bgMusic = new GreenfootSound("main_menu.mp3");
    /**
     * Constructor for objects of class MainMenu.
     * 
     */
    public MainMenu()
    {
        GreenfootImage bg = new GreenfootImage("main_menu.png");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);
        
        Button start_button = new Button("new_game");
        addObject(start_button, 498, 391);
        Button exit_button = new Button("exit");
        addObject(exit_button, 498, 465);
<<<<<<< HEAD
        
        bgMusic.setVolume(20);
=======
        Button controls_button = new Button("controls");
        addObject(controls_button, 498, 539);
        
>>>>>>> 5699c7af9ff53c52ba47eb774bbb64675630511e
    }
    
    public void started()
    {
        bgMusic.playLoop();
    }
    
    public void stopped()
    {
        bgMusic.stop();
    }
    
    public static void stop_music()
    {
        bgMusic.stop();
    }
}
