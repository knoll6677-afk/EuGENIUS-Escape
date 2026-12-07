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
    private SecurityCamera camera;
    private DisguiseTutorial tutorial;
    private Disguise disguise;
    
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
        
        spawnHilly(500, 350);
        spawnPatrolFan(420, 100);
        spawnPatrolFan(500, 100);
        spawnPatrolFan(50, 200);
        spawnPatrolFan(950, 200);
        spawnRoamingFan(350, 400);
        spawnRoamingFan(650, 400);
        camera = spawnCamera(390, 300, "right");
        
        GameWorld.setHasKey(false);
        Eugene.setLevel(3);
        
        //add collisions
        addObject(new Wall(100, 180), 600, 538);
        addObject(new Wall(100, 180), 401, 538);
        addObject(new Wall(170, 90), 837, 501);
        addObject(new Wall(180, 95), 498, 220);
        addObject(new Wall(170, 110), 162, 513);
        addObject(new Wall(170, 90), 757, 227);
        addObject(new Wall(170, 90), 240, 226);
        addObject(new Wall(30, 55), 768, 363);
        addObject(new Wall(30, 55), 169, 444);
        addObject(new Wall(30, 55), 766, 164);
        addObject(new Wall(30, 55), 581, 280);
        addObject(new Wall(30, 100), 932, 74);
        addObject(new Wall(30, 100), 934, 622);
        addObject(new Wall(30, 100), 69, 620);
        addObject(new Wall(30, 100), 67, 69);
        addObject(new Wall(20, 90), 18, 348);
        addObject(new Wall(20, 90), 978, 342);
        addObject(new Wall(20, 90), 893, 68);
        addObject(new Wall(20, 90), 624, 64);
        addObject(new Wall(20, 90), 376, 67);
        addObject(new Wall(20, 90), 110, 64);
        addObject(new Wall(80, 80), 501, 348);
        
        if (Eugene.getDisguise().equals("disguise2.png"))
        {
            Eugene.setDisguise("disguise2.png");
            
            tutorial = new DisguiseTutorial(2);
            disguise = new Disguise("disguise2.png", tutorial);
        }
        
        else
        {
            Eugene.setDisguise("disguise1.png");
            
            tutorial = new DisguiseTutorial(1);
            disguise = new Disguise("disguise1.png", tutorial);
        }
        
        GameWorld.setHearts();
        
        addObject(disguise, getWidth()-50, 50);
        addObject(tutorial, 702, 65);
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
