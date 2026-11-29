import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Stage3 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Stage3 extends Stages
{
    private Exit door;
    private Key a;
    /**
     * Constructor for objects of class Stage3.
     * 
     */
    public Stage3()
    {
        GreenfootImage bg = new GreenfootImage("casino.png");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);
        
        spawnPlayer(500, 680);
        door = spawnExit(500, 50);
        a = spawnKey(625, 300);
        GameWorld.setHearts();
        GameWorld.setHasKey(false);
        Eugene.setLevel(3);
    }
    
    public void act() {
        super.act();
        if (GameWorld.getHasKey()) {
            door.updateStatus(true);
        }
    }
    
    public static int getStageNum() {
        return 1;
    }
}
