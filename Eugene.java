import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Fan here.
 * 
 * @author Eugene Kim
 * @version 11.04.2026
 */
public class Eugene extends Actor
{
    private static int moveSpeed;
    private static final int normalSpeed = 3;
    private static final int boostSpeed = 5;
    private static boolean isInvincible;
    private static final int invincibilityTimer = 180;
    private static int currentTimer = 180;
    private static String currentDisguise = "None";
    private static int lastX;
    private static int lastY;
    private static GreenfootSound hurtSound;
    private static GreenfootSound pickupSound;
    private GreenfootImage idleImg;
    private GreenfootImage upImg;
    private GreenfootImage downImg;
    private GreenfootImage leftImg;
    private GreenfootImage rightImg;
    private static int level = 1;
    private static boolean hasMoved = false;
    private static boolean hasSecondDisguise = false;
    /**
     * Act - do whatever the fan wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public Eugene() {
        moveSpeed = normalSpeed;
        isInvincible = false;
        
        idleImg = new GreenfootImage("eugene_idle.png");
        upImg = new GreenfootImage("eugene_up.png");
        downImg = new GreenfootImage("eugene_down.png");
        leftImg = new GreenfootImage("eugene_left.png");
        rightImg = new GreenfootImage("eugene_right.png");
        
        leftImg.scale((int) (leftImg.getWidth() * 1.5), (int) (leftImg.getHeight() * 1.5));
        rightImg.scale((int) (rightImg.getWidth() * 1.5), (int) (rightImg.getHeight() * 1.5));
        upImg.scale((int) (upImg.getWidth() * 1.5), (int) (upImg.getHeight() * 1.5));
        downImg.scale((int) (downImg.getWidth() * 1.5), (int) (downImg.getHeight() * 1.5));
        idleImg.scale((int) (idleImg.getWidth() * 1.5), (int) (idleImg.getHeight() * 1.5));
        
        setImage(idleImg);
        
        //hurtSound = new GreenfootSound("background.mp3");
        //pickupSound = new GreenfootSound("background.mp3");
    }
    
    public void act()
    {  
        handleMovement();
    }
    
    public static boolean getHasMoved() {
        return hasMoved;
    }
    
    public static boolean getInvincibility() {
        return isInvincible;
    }
    
    public static int getPlayerX() {
        return lastX;
    }
    
    public static int getPlayerY() {
        return lastY;
    }
    
    public static void setLevel(int num) {
        level = num;
    }
    
    private void handleMovement() {
        boolean moving = false;
        int startingX = getX();
        int startingY = getY();
        if (Greenfoot.isKeyDown("a") || Greenfoot.isKeyDown("left")) {
            setImage(leftImg);
            moving = true;
            for (int i = 0; i < moveSpeed; i++) 
            {
                lastX = getX();
                setLocation(getX() - 1, getY());
                
                if (checkCollisions() == 2) {
                    setLocation(lastX, getY());
                    break;
                }
            }
        }
        if (Greenfoot.isKeyDown("d") || Greenfoot.isKeyDown("right")) {
            setImage(rightImg);
            moving = true;
            for (int i = 0; i < moveSpeed; i++)
            {
                lastX = getX();
                setLocation(getX() + 1, getY()); 
                if (checkCollisions() == 2) {
                    setLocation(lastX, getY());
                    break;
                }
            }
        }
        if (Greenfoot.isKeyDown("w") || Greenfoot.isKeyDown("up")) {
            setImage(upImg);
            moving = true;
            for (int i = 0; i < moveSpeed; i++)
            {
                lastY = getY();
                setLocation(getX(), getY() - 1);
                if (checkCollisions() == 2) {
                    setLocation(getX(), lastY);
                    break;
                }
            }
        }
        if (Greenfoot.isKeyDown("s") || Greenfoot.isKeyDown("down")) {
            setImage(downImg);
            moving = true;
            for (int i = 0; i < moveSpeed; i++)
            {
                lastY = getY();
                setLocation(getX(), getY() + 1);
                if (checkCollisions() == 2) {
                    setLocation(getX(), lastY);
                    break;
                }
            }
        }
        if(!moving) {
            setImage(idleImg);
        }
        
        hasMoved = (getX() != startingX || getY() != startingY);
    }
    
    public int checkCollisions() {
        if (getObjectsInRange(10, Fan.class).size()>0 || getObjectsInRange(10, Hilly.class).size()>0) {
            isInvincible = true;
            if (currentTimer > 0) {
                currentTimer--;
            } else {
                currentTimer = invincibilityTimer;
                isInvincible = false;
            }
            return 1;
        } else if (isTouching(Barricade.class) || isTouching(MazeWall.class) || isTouching(Wall.class)) {
            return 2;
        } else if (isTouching(Exit.class)) {
            if (GameWorld.getHasKey()) {
                if (level == 1) {
                    equipDisguise("disguise1.png");
                    Greenfoot.setWorld(new Stage2Msg());
                } else if (level == 2) {
                    Greenfoot.setWorld(new Stage3Msg());
                } else if (level == 3 && !GameWorld.getSecretStage()) {
                    GameWorld.triggerWin();
                    Stages.stop_music();
                    Greenfoot.playSound("win.mp3");
                } else if (level == 3 && GameWorld.getSecretStage()) {
                    Greenfoot.setWorld(new SecretMsg());
                } else if (level == 4) {
                    GameWorld.triggerWin();
                    Stages.stop_music();
                    Greenfoot.playSound("win.mp3");
                }
            }
        } else if (isTouching(Door.class)) {
            if (getX() == 484) {
                setLocation(getX()+50, getY());
            } else if (getX() == 486) {
                setLocation(getX()-50, getY());
            }
        }
        return 0;
    }
    public static void unlockSecondDisguise()
    {
        hasSecondDisguise = true;
    }
    public static boolean hasSecondDisguise()
    {
        return hasSecondDisguise;
    }
    public void equipDisguise(String disguise) {
        currentDisguise = disguise;
    }
    
    public static void setDisguise(String disguise) 
    {
        currentDisguise = disguise;
        updateDisguiseEffects();
    }
    
    private static void updateDisguiseEffects()
    {
        if (currentDisguise.equals("disguise2.png"))
        {
            moveSpeed = boostSpeed;
        }
        else
        {
            moveSpeed = normalSpeed;
        }
        
        GameWorld.updateHearts();
    }
    
    public static void removeDisguise() {
        hasSecondDisguise = false;
        currentDisguise = "None";
        updateDisguiseEffects();
    }
    
    public static String getDisguise() {
        return currentDisguise;
    }
}
