package main;
import java.awt.Color;
import java.util.Random;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
import java.awt.Font;
import java.awt.RenderingHints;
//my file
import mino.Mino;
import mino.Block;
import mino.Mino_L1;
import mino.Mino_L2;
import mino.Mino_Z1;
import mino.Mino_Z2;
import mino.Mino_Square;
import mino.Mino_Bar;
import mino.Mino_T;
public class PlayManager {
    //main play area
    final int width=360;
    final int height=600;
    public static int l_x;
    public static int r_x;
    public static int t_y;
    public static int b_y;
//Mino
    Mino currentMino;
    final int mino_start_x;
    final int mino_start_y;
//Others
public static int dropInterval = 60;
//start the place to set Mino
    public PlayManager(){
        l_x = (GamePanel.PANEL_WIDTH/2)-(width/2); //middle of the window
        r_x = l_x+width;
        t_y = 50;
        b_y = t_y+height;
        //start drop mino
        mino_start_x = l_x +(width/2) - Block.size;
        mino_start_y = t_y + Block.size;
        // set the starting mino
        currentMino = pickMino();

        currentMino.setXY(mino_start_x,mino_start_y);

    }
    public void update(){
        currentMino.update();
    }
    // random pick Mino
    private Mino pickMino(){
        Mino mino = null;
        int i = new Random().nextInt(7);
        switch(i){
            case 0:mino = new Mino_L1();break; 
            case 1:mino = new Mino_L2();break; 
            case 2:mino = new Mino_Bar();break; 
            case 3:mino = new Mino_Z1();break; 
            case 4:mino = new Mino_Z2();break; 
            case 5:mino = new Mino_Square();break; 
            case 6:mino = new Mino_T();break; 
        }
        return mino;
    }
    public void draw(Graphics2D g2){
        //draw play area
        g2.setColor(Color.white);
        g2.setStroke(new BasicStroke(4f));
        g2.drawRect(l_x-4,t_y-4,width+8,height+8);
        //draw next Mino frame
        int x = r_x+100;
        int y = b_y -200;
        g2.drawRect(x,y,200,200);
        g2.setFont(new Font("Arial",Font.PLAIN,30));
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.drawString("NEXT", x+60, y+30);
//draw the pause text
        g2.setColor(Color.yellow);
        g2.setFont(g2.getFont().deriveFont(50f));
        if ( KeyHandler.pause){
            x= l_x+100;
            y=t_y+300;
            g2.drawString("PAUSE",x,y);
        }
        //Draw the currentMino
        if ( currentMino!= null){
            currentMino.draw(g2);
        }
        
    }
}
