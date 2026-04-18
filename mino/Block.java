package mino;
import java.awt.Rectangle;
import java.awt.Color;
import java.awt.Graphics2D;

public class Block extends Rectangle{
    public int x,y;
    public static int size = 30;
    public Color c;
    public Block( Color c){
        this.c=c;
    }
    public void draw(Graphics2D g2){
        int margin = 2;
        g2.setColor(c);
        g2.fillRect(x+margin,y+margin,size-2*margin,size-2*margin);
    }

    
}
