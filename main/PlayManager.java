package main;
import java.awt.Color;
import java.util.Random;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
import java.awt.Font;
import java.awt.RenderingHints;
import java.util.ArrayList;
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
//next Mino
    Mino nextMino;
    final int nextMino_x;
    final int nextMino_y;
    public static ArrayList<Block> staticBlocks = new ArrayList<>();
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
        //set the next mino
        nextMino_x= r_x+130;
        nextMino_y= b_y-420;
        nextMino= pickMino();
        nextMino.setXY(nextMino_x,nextMino_y);

    }

    public void update(){


        if(currentMino.activate){
        currentMino.update();}
        else{
            // if currentmino not active, put in static Block
            staticBlocks.add(currentMino.b[0]);
            staticBlocks.add(currentMino.b[1]);
            staticBlocks.add(currentMino.b[2]);
            staticBlocks.add(currentMino.b[3]);


            currentMino.deactivating = false;

            currentMino=nextMino;
            currentMino.setXY(mino_start_x,mino_start_y);
            nextMino = pickMino();
            nextMino.setXY(nextMino_x,nextMino_y);
            checkDelete();
        }
    }
    public void checkDelete(){
        int x = l_x;
        int y = t_y;
        int blockCount=0;
        while(x<r_x && y<b_y){

            for( int i = 0; i<staticBlocks.size() ; i++ ){
                if(staticBlocks.get(i).x == x && staticBlocks.get(i).y == y){
                    //increase if static block
                    blockCount++;
                }
            }


            x+=Block.size;
            if(x==r_x){
                if(blockCount == 12){
                    for( int i = staticBlocks.size() -1; i>-1; i--){
                        if(staticBlocks.get(i).y == y){
                            staticBlocks.remove(i);
                        }
                    }
                    for( int i = 0; i< staticBlocks.size();i++){
                        if(staticBlocks.get(i).y < y){
                            staticBlocks.get(i).y +=Block.size;
                        }
                    }
                }
                blockCount=0;
                x=l_x;
                y+=Block.size;
            }
        }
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
        int x = r_x +50;
        int y = b_y -500;
        g2.drawRect(x,y,200,200);
        g2.setFont(new Font("Arial",Font.PLAIN,30));
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.drawString("NEXT", x+55, y-30);
//draw the pause text
        g2.setColor(Color.green);
        g2.setFont(g2.getFont().deriveFont(80f));
        if ( KeyHandler.pause){
            x= l_x;
            y=t_y+300;
            g2.drawString("PAUSED",x,y);
        }
        for(int i =0; i < staticBlocks.size();i++){
            staticBlocks.get(i).draw(g2);
        }
        //Draw the currentMino
        if ( currentMino!= null){
            currentMino.draw(g2);
        }
        //draw the next mino
        nextMino.draw(g2);
        
    }
}
