import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Stage1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Stage1 extends Stages
{
    
    private Exit door;
    private Key a;
    
    /**
     * Constructor for objects of class Stage1.
     * 
     */
    
    public Stage1()
    {    
        GreenfootImage bg = new GreenfootImage("concert_hall.jpg");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);
        
        Eugene.removeDisguise();
        spawnPlayer(50, 380);
        door = spawnExit(980, 380);
        a = spawnKey(500, 350);
        
        spawnCrowdFan(280, 380);
        spawnCrowdFan(500, 420);
        spawnCrowdFan(500, 500);
        spawnCrowdFan(450, 300);
        spawnCrowdFan(840, 360);
        
        GameWorld.setHearts();
        GameWorld.setHasKey(false);
        Eugene.setLevel(1);
        
        //add collisions for the items in the image
        addObject(new Wall(90, 75), 395, 366);
        addObject(new Wall(90, 100), 604, 351);
        addObject(new Wall(175, 150), 168, 483);
        addObject(new Wall(175, 150), 824, 480);
        addObject(new Wall(1500, 100), 512, 170);
        addObject(new Wall(90, 100), 957, 210);
        addObject(new Wall(90, 100), 48, 210);
        addObject(new Wall(35, 85), 391, 230);
        addObject(new Wall(35, 85), 611, 247);
        addObject(new Wall(30, 30), 452, 427);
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
