import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Button here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Button extends Actor
{
    
    private String action; 
    private String state;
    
    /**
     * Act - do whatever the Button wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
   
    public Button(String input)
    {
        action = input;
        state = input;
        image();
    }
    
    public void image()
    {
        if (action.equals("new_game"))
        {
            GreenfootImage buttonImg = new GreenfootImage("button_rectangle_depth_gloss_yellow.png");           
            GreenfootImage textImg = new GreenfootImage("START", 48, Color.WHITE, new Color(0, 0, 0, 0));

            int x = (buttonImg.getWidth() - textImg.getWidth()) / 2;
            int y = (buttonImg.getHeight() - textImg.getHeight()) / 2;

            buttonImg.drawImage(textImg, x, y);
            setImage(buttonImg);
        }
        
        if (action.equals("exit"))
        {
            GreenfootImage buttonImg = new GreenfootImage("button_rectangle_depth_gloss_blue.png");
            GreenfootImage textImg = new GreenfootImage("EXIT", 48, Color.WHITE, new Color(0, 0, 0, 0));
            
            int x = (buttonImg.getWidth() - textImg.getWidth()) / 2;
            int y = (buttonImg.getHeight() - textImg.getHeight()) / 2;
            
            buttonImg.drawImage(textImg, x, y);
            setImage(buttonImg);
        }
        
        if (action.equals("controls"))
        {
            GreenfootImage buttonImg = new GreenfootImage("button_rectangle_depth_gloss_red.png");
            GreenfootImage textImg = new GreenfootImage("CONTROLS", 36, Color.WHITE, new Color(0, 0, 0, 0));
            
            int x = (buttonImg.getWidth() - textImg.getWidth()) / 2;
            int y = (buttonImg.getHeight() - textImg.getHeight()) / 2;
            
            buttonImg.drawImage(textImg, x, y);
            setImage(buttonImg);
        }
        
        if (action.equals("return"))
        {
            GreenfootImage buttonImg = new GreenfootImage("button_rectangle_depth_gloss_red.png");
            GreenfootImage textImg = new GreenfootImage("RETURN", 48, Color.WHITE, new Color(0, 0, 0, 0));
            
            int x = (buttonImg.getWidth() - textImg.getWidth()) / 2;
            int y = (buttonImg.getHeight() - textImg.getHeight()) / 2;
            
            buttonImg.drawImage(textImg, x, y);
            setImage(buttonImg);
        }
        
        if (action.equals("next4") || action.equals("next1") || action.equals("next2") || action.equals("next3"))
        {
            GreenfootImage buttonImg = new GreenfootImage("button_rectangle_depth_gloss_yellow.png");           
            GreenfootImage textImg = new GreenfootImage("NEXT", 48, Color.WHITE, new Color(0, 0, 0, 0));

            int x = (buttonImg.getWidth() - textImg.getWidth()) / 2;
            int y = (buttonImg.getHeight() - textImg.getHeight()) / 2;

            buttonImg.drawImage(textImg, x, y);
            setImage(buttonImg);
        }
        
        if (action.equals("choose1") || action.equals("choose2") || action.equals("choose3") || action.equals("choose4"))
        {
            GreenfootImage buttonImg = new GreenfootImage("button_rectangle_depth_gloss_red.png");
            GreenfootImage textImg = new GreenfootImage("CHOOSE", 48, Color.WHITE, new Color(0, 0, 0, 0));
            
            int x = (buttonImg.getWidth() - textImg.getWidth()) / 2;
            int y = (buttonImg.getHeight() - textImg.getHeight()) / 2;
            
            buttonImg.drawImage(textImg, x, y);
            setImage(buttonImg);
        }
    }
    
    public void act()
    {
        if (Greenfoot.mousePressed(this))
        {
            if (state.equals("new_game"))
            {
                MainMenu.stop_music();
                Greenfoot.setWorld(new Stage1Msg());
                Stages.start_music();
            }
            
            if (state.equals("exit"))
            {
                MainMenu.stop_music();
                Greenfoot.stop();
            }
            
            if (state.equals("controls")) {
                Greenfoot.setWorld(new ControlDesc());
            }
            
            if (state.equals("return")) {
                Greenfoot.setWorld(new MainMenu());
            }
            
            if (state.equals("next1")) {
                Greenfoot.setWorld(new Stage1());
            }
            
            if (state.equals("next2")) {
                Greenfoot.setWorld(new Stage2());
            }
            
            if (state.equals("next3")) {
                Greenfoot.setWorld(new Stage3());
            }
            
            if (state.equals("next4")) {
                Greenfoot.setWorld(new Secret());
            }
            
            if (state.equals("choose1")) {
                Eugene.setDisguise("disguise1.png");
                Greenfoot.setWorld(new Stage3Msg());
            }
            
            if (state.equals("choose2")) {
                Eugene.setDisguise("disguise2.png");
                Greenfoot.setWorld(new Stage3Msg());
            }
            
            if (state.equals("choose3")) {
                Eugene.setDisguise("disguise1.png");
                Greenfoot.setWorld(new SecretMsg());
            }
            
            if (state.equals("choose4")) {
                Eugene.setDisguise("disguise2.png");
                Greenfoot.setWorld(new SecretMsg());
            }
        }
    }
}
