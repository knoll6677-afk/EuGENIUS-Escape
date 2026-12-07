import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class PatrolFan here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class PatrolFan extends Fan
{
    
    private int orientation;
    private int start;
    private int end;
    private int old;
    private boolean positive;
    private boolean set;
    private String preset;
    
    public PatrolFan() {
        GreenfootImage img = new GreenfootImage("patrol_fan.png");
        img.scale(20, 50); // Optional: resize before applying
        setImage(img);
        baseSpeed = 2;
        set = true;
        orientation = Greenfoot.getRandomNumber(2);
    }
    
    public PatrolFan(String preset) {
        GreenfootImage img = new GreenfootImage("patrol_fan.png");
        img.scale(20, 50); // Optional: resize before applying
        setImage(img);
        baseSpeed = 2;
        set = true;
        if (preset.equals("right")) {
            orientation = 0;
        } else if (preset.equals("up")) {
            orientation = 1;
        }
    }
    
    /**
     * Act - do whatever the PatrolFan wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        if (set) {
            set = false;
            if (orientation == 0) {
                start = getX();
                if (start + 200 >= getWorld().getWidth()) {
                    end = start - 200;
                    positive = false;
                } else {
                    end = start + 200;
                    positive = true;
                }
            } else {
                start = getY();
                if (start + 200 >= getWorld().getHeight()) {
                    end = start - 200;
                    positive = false;
                } else {
                    end = start + 200;
                    positive = true;
                }
            }
        }
        
        if (getWorld() != null) {
            calculatePatrolPath();
            if (checkCollisions() == 2) {
                if (orientation == 0) {
                    if (start > end) {
                        end = getX()+2;
                        setLocation(getX()+2, getY());
                        positive = true;
                    } else {
                        positive = false;
                        end = getX()-2;
                        setLocation(getX()-2, getY());
                    }
                } else {
                    if (start > end) {
                        end = getY()+2;
                        setLocation(getX(), getY()+2);
                        positive = true;
                    } else {
                        positive = false;
                        end = getY()-2;
                        setLocation(getX(), getY()-2);
                    }
                }
            }
        }
    }
    
    public void calculatePatrolPath() {
        if (orientation == 0) {
            if (positive) {
                old = getX();
                setLocation(getX()+baseSpeed, getY());
                if (getX() == end || getX() == start) {
                    positive = false;
                }
            } else {
                old = getX();
                setLocation(getX()-baseSpeed, getY());
                if (getX() == end || getX() == start) {
                    positive = true;
                }
            }
        } else {
            if (positive) {
                old = getY();
                setLocation(getX(), getY()+baseSpeed);
                if (getY() == end || getY() == start) {
                    positive = false;
                }
            } else {
                old = getY();
                setLocation(getX(), getY()-baseSpeed);
                if (getY() == end || getY() == start) {
                    positive = true;
                }
            }
        }
    }
}
