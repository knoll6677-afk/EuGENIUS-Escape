import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class RoamingFan here.
 * 
 * @author Eugene Kim
 * @version 11.20.26
 */
public class RoamingFan extends Fan
{
    
    private int direction;
    private int worldHeight;
    private int worldWidth;
    private boolean set;
    
    public RoamingFan() {
        GreenfootImage img = new GreenfootImage("roaming_fan.png");
        img.scale(20, 50); // Optional: resize before applying
        setImage(img);
        baseSpeed = 3;
        set = true;
    }
    
    /**
     * Act - do whatever the RoamingFan wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        if (set) {
            set = false;
            direction = Greenfoot.getRandomNumber(4);
            worldHeight = getWorld().getHeight();
            worldWidth = getWorld().getWidth();
        }
        if (getWorld() != null) {
            move();
            if (checkCollisions() == 2) {
                if (direction < 2) {
                    direction += 2;
                } else {
                    direction -= 2;
                }
            }
        }
    }
    
    public int newDirection(int current, int delta) {
        if (delta == 0) {
            if (current-1 == -1) {
                 return 3;
            }
            return current-=1;
        } else {
            if (current+1 == 4) {
                return 0;
            }
            return current+=1;
        }
    }
    
    public void move() {
        if (direction == 0) {
            setLocation(getX(), getY()+baseSpeed);
        } else if (direction == 1) {
            setLocation(getX() + baseSpeed, getY());
        } else if (direction == 2) {
            setLocation(getX(), getY() - baseSpeed);
        } else {
            setLocation(getX() - baseSpeed, getY());
        }
        
        if (getX() == 1 || getX() == worldWidth-1 || getY() == 1 || getY() == worldHeight-1 || Greenfoot.getRandomNumber(100) < 10) {
            direction = newDirection(direction, Greenfoot.getRandomNumber(2));
        }
    }
}


