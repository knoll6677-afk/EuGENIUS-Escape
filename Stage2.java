import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Stage2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Stage2 extends Stages
{
    private Exit door;
    private Key a;
    /**
     * Constructor for objects of class Stage2.
     * 
     */
    public Stage2()
    {
        GreenfootImage bg = new GreenfootImage("rooms-composed.png");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);
        
        spawnPlayer(60, 100);
        door = spawnExit(800, 650);
        a = spawnKey(600, 250);
        GameWorld.setHearts();
        GameWorld.setHasKey(false);
        Eugene.setLevel(2);
        
        //add collisions
        addObject(new Wall(35, 75), 369, 480);
        addObject(new Wall(35, 75), 691, 232);
        addObject(new Wall(35, 75), 385, 203);
        addObject(new Wall(35, 75), 94, 290);
        addObject(new Wall(35, 75), 544, 549);
        addObject(new Wall(35, 75), 691, 577);
        addObject(new Wall(120, 30), 340, 354);
        addObject(new Wall(120, 30), 126, 350);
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
