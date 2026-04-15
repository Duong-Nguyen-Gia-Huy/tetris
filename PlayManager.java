import java.awt.Color;
// import javax.swing.*;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
import java.awt.Font;
import java.awt.RenderingHints;

public class PlayManager {
    //main play area
    final int width=360;
    final int height=600;
    public static int l_x;
    public static int r_x;
    public static int t_y;
    public static int b_y;

    public PlayManager(){
        l_x = (1280/2)-(width/2); //middle of the window
        r_x = l_x+width;
        t_y = 50;
        b_y = t_y+height;
    }
    public void update(){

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
    }
}
