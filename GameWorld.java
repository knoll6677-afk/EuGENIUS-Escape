import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class GameWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class GameWorld extends World
{
    
    private static int hearts;
    private static boolean hasKey = false;
    public static Disguise disguise;
    private static int maxHearts = 3;
    
    /**
     * Constructor for objects of class GameWorld.
     * 
     */
    
    public GameWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1000, 700, 1); 
    }
    
    public void act()
    {
        if (Greenfoot.isKeyDown("t"))
        {
            for (Wall wall : getObjects(Wall.class))
            {
                int width = wall.getImage().getWidth();
                int height = wall.getImage().getHeight();
                System.out.println("addObject(new Wall(" + width + ", " + height + "), " + wall.getX() + ", " + wall.getY() + ");");
            }
            System.out.println("-----------------------------------------------------------------------------------");
        
            Greenfoot.delay(20);
        }
    }
    
    public static void setHearts() {
        maxHearts = 3;
        
        if (Eugene.getDisguise().equals("disguise1.png"))
        {
            maxHearts = 4;
        }
        
        hearts = maxHearts;
    }
    
    public static int getHearts()
    {
        return hearts;
    }
    
    public static void loseHearts()
    {
        hearts -= 1;
        Greenfoot.playSound("hurt.wav");
    }
    
    public static void updateHearts()
    {
        if (Eugene.getDisguise().equals("disguise1.png"))
        {
            maxHearts = 4;
        }
        else
        {
            maxHearts = 3;
        }
        
        if (hearts > maxHearts)
        {
            hearts = maxHearts;
        }
    }
    
    public static boolean getHasKey()
    {
        return hasKey;
    }
    
    public static void setHasKey(boolean state)
    {
        hasKey = state;
    }

    public static void triggerGameOver()
    {
        Greenfoot.setWorld(new GameOver());
    }
    
    public static void triggerWin()
    {
        Greenfoot.setWorld(new Win());
    }
    
    public static boolean getSecretStage()
    {
        int chance = Greenfoot.getRandomNumber(100);
        
        if (chance < 50)
        {
            return true;
        }
        
        else
        {
            return false;
        }
    }
    
    Eugene eugene = new Eugene();
    public void spawnPlayer(int x, int y)
    {
        addObject(eugene, x, y);
    }
    
    public void spawnCrowdFan(int x, int y) {
        CrowdFan fan = new CrowdFan();
        addObject(fan, x, y);
    }
    
    public void spawnPatrolFan(int x, int y) {
        PatrolFan fan = new PatrolFan();
        addObject(fan, x, y);
    }
    
    public void spawnPatrolFanDirected(int x, int y, String preset) {
        PatrolFan fan = new PatrolFan(preset);
        addObject(fan, x, y);
    }
    
    public void spawnRoamingFan(int x, int y) {
        RoamingFan fan = new RoamingFan();
        addObject(fan, x, y);
    }
    
    public SecurityCamera spawnCamera(int x, int y, String direction) {
        SecurityCamera camera = new SecurityCamera(direction);
        addObject(camera, x, y);
        return camera;
    }
    
    public void spawnHilly(int x, int y) {
        Hilly boss = new Hilly();
        addObject(boss, x, y);
    }
    
    public void spawnDoor(int x, int y) {
        Door pass = new Door();
        addObject(pass, x, y);
    }
    
    public Exit spawnExit(int x, int y) {
        Exit door = new Exit();
        addObject(door, x, y);
        return door;
    }
    
    public Key spawnKey(int x, int y) {
        Key a = new Key();
        addObject(a, x, y);
        return a;
    }
}
