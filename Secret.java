import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Secret here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Secret extends Stages
{
    
    private Exit door;
    
    /**
     * Constructor for objects of class Secret.
     * 
     */
    
    public Secret()
    {
        GreenfootImage bg = new GreenfootImage("secret_level.jpg");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);
        
        GameWorld.setHearts();
        GameWorld.setHasKey(false);
        Eugene.setLevel(4);
        
        addObject(new Key(), 535, 161);
        spawnPlayer(162, 660);
        addObject(new Anning(), 533, 336);
        door = spawnExit(980, 97);
        
        //add fans
        addObject(new RoamingFan(), 904, 305);
        addObject(new RoamingFan(), 545, 440);
        addObject(new PatrolFan(), 838, 242);
        
        //add collisions
        addObject(new Wall(175, 50), 596, 531);
        addObject(new Wall(100, 50), 749, 496);
        addObject(new Wall(170, 50), 346, 535);
        addObject(new Wall(30, 175), 553, 610);
        addObject(new Wall(30, 175), 100, 618);
        addObject(new Wall(30, 400), 323, 319);
        addObject(new Wall(200, 30), 902, 525);
        addObject(new Wall(100, 50), 749, 336);
        addObject(new Wall(30, 350), 786, 166);
        addObject(new Wall(30, 180), 746, 238);
        addObject(new Wall(70, 20), 182, 470);
        addObject(new Wall(40, 40), 126, 501);
        addObject(new Wall(40, 40), 248, 500);
        addObject(new Wall(125, 30), 354, 136);
        addObject(new Wall(125, 30), 695, 134);
        addObject(new Wall(60, 50), 391, 173);
        addObject(new Wall(60, 50), 673, 167);
        addObject(new Wall(200, 30), 528, 96);
    }
    
    public void act()
    {
        super.act();
        if (GameWorld.getHasKey())
        {
            door.updateStatus(true);
        }
    }
    
    public static int getStageNum()
    {
        return 4;
    }
}
