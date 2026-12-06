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
        a = spawnKey(850, 180);
        
        spawnDoor(485, 220);
        spawnDoor(485, 665);
        
        spawnPatrolFan(250, 300);
        spawnPatrolFanDirected(450, 500, "up");
        spawnPatrolFanDirected(920, 250, "right");
        spawnPatrolFan(150, 400);
        spawnPatrolFan(200, 550);
        spawnPatrolFanDirected(750, 250, "right");
        spawnPatrolFan(140, 500);
        spawnPatrolFan(300, 200);
        spawnPatrolFanDirected(400, 670, "right");
        spawnPatrolFanDirected(450, 250, "up");
        spawnPatrolFanDirected(570, 220, "up");
        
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
        addObject(new Wall(85, 65), 132, 577);
        addObject(new Wall(55, 30), 347, 555);
        addObject(new Wall(40, 40), 416, 581);
        addObject(new Wall(170, 40), 164, 148);
        addObject(new Wall(40, 40), 57, 179);
        addObject(new Wall(55, 30), 357, 121);
        addObject(new Wall(35, 75), 424, 111);
        addObject(new Wall(40, 50), 412, 70);
        addObject(new Wall(1700, 30), 232, 46);
        addObject(new Wall(500, 30), 748, 360);
        addObject(new Wall(40, 30), 526, 626);
        addObject(new Wall(40, 40), 949, 577);
        addObject(new Wall(55, 30), 357, 555);
        addObject(new Wall(80, 95), 626, 467);
        addObject(new Wall(80, 95), 749, 467);
        addObject(new Wall(35, 65), 858, 462);
        addObject(new Wall(40, 70), 532, 419);
        addObject(new Wall(60, 60), 884, 609);
        addObject(new Wall(55, 80), 917, 432);
        addObject(new Wall(55, 80), 570, 141);
        addObject(new Wall(55, 80), 713, 124);
        addObject(new Wall(40, 30), 634, 133);
        addObject(new Wall(30, 30), 742, 174);
        addObject(new Wall(105, 35), 826, 118);
        addObject(new Wall(40, 75), 929, 119);
        addObject(new Wall(40, 30), 129, 239);
        addObject(new Wall(40, 30), 209, 239);
        
        //add disguise
        DisguiseTutorial tutorial = new DisguiseTutorial(1);
        Disguise disguise = new Disguise("disguise1.png", tutorial);        
        addObject(disguise, getWidth() - 50, 50);
        addObject(tutorial, 702, 65);
        ///spawnDisguisePickup();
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
    /*
    private void spawnDisguisePickup()
    {
        int randomX;
        int randomY;
    
        boolean validLocation = false;
        int attempts = 0;
    
        while (!validLocation && attempts < 100)
        {
            randomX = Greenfoot.getRandomNumber(getWidth() - 100) + 50;
            randomY = Greenfoot.getRandomNumber(getHeight() - 100) + 50;
    
            if (getObjectsAt(randomX, randomY, Wall.class).isEmpty() && getObjectsAt(randomX, randomY, DisguiseTutorial.class).isEmpty())
            {
                validLocation = true;
                addObject(new Disguise("disguise2.png", null, false, true), randomX, randomY);
            }
    
            attempts++;
        }
    }
    */
}
