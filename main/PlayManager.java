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
//music name
    public static Sound music = new Sound();
    public static Sound se = new Sound();
//effect
    boolean effectCounterOn;
    int effectCounter=0;
    ArrayList<Integer> effectY = new ArrayList<>();
//lvl+ score
    int level=1;
    int score=0;
    int lines=0;
//gameover
    boolean gameOver=false;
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
            //check if the game over
            if(currentMino.b[0].x == mino_start_x && currentMino.b[0].y == mino_start_y){
                //mean if the next Mino cant move at all, then game over
                gameOver=true;

                
            }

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
        int lineCount = 0;
        int scoreP=0;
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
                    GamePanel.se.play(1,false);
                    
                    lines++;
                    


                    
                    effectCounterOn=true;
                    effectY.add(y);

                    for( int i = staticBlocks.size() -1; i>-1; i--){
                        if(staticBlocks.get(i).y == y){
                            staticBlocks.remove(i);
                        }
                    }
                    
                    //if reach certain score-> increase speed
                    if(lines%10 ==0 && dropInterval >1){
                        level +=1;
                        if(dropInterval >10){
                            dropInterval-=10;
                        }
                        else{
                            dropInterval -=1;
                        }
                    }

                    
                    for( int i = 0; i< staticBlocks.size();i++){
                        if(staticBlocks.get(i).y < y){
                            staticBlocks.get(i).y +=Block.size;
                        }
                    }
                    lineCount++;
                }
                blockCount=0;
                x=l_x;
                y+=Block.size;
            }

        }
        if(lineCount>0){
            GamePanel.se.play(1,false);
            switch(lineCount){
                case 1: scoreP=lineCount*40*level;
                case 2: scoreP=lineCount*100*level;
                case 3:scoreP=lineCount*300*level;
                case 4: scoreP=lineCount*1200*level;
            }
            score+=scoreP;
            lineCount=0;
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
        g2.drawRect(x,y-30,300,230);
        g2.setFont(new Font("Arial",Font.PLAIN,30));
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.drawString("NEXT", x+55, y);
        g2.drawRect(x,y+200,300,300);
//score+ lvl
        x+=40;
        y+=280;
        g2.drawString("LEVEL:"+level,x-30,y); y+=70;
        g2.drawString("LINES: "+lines,x-30,y);y+=70;
        g2.drawString("SCORE: "+score,x-30,y);
//tittle
        x= 35;
        y=t_y+320;
        g2.setColor(Color.white);
        g2.setFont(new Font("Times New Roman", Font.ITALIC,60));
        g2.drawString("TETRIS",x,y);
//draw block
        for(int i =0; i < staticBlocks.size();i++){
            staticBlocks.get(i).draw(g2);
        }
        //draw effect
        if(effectCounterOn){
            effectCounter++;

            g2.setColor(Color.yellow);
            for ( int i = 0; i<effectY.size();i++){
                g2.fillRect(l_x, effectY.get(i),width,Block.size);
            }
            if (effectCounter == 10){
                effectCounterOn = false;
                effectCounter = 0;
                effectY.clear();
            }
        }
        //Draw the currentMino
        if ( currentMino!= null){
            currentMino.draw(g2);
        }
        //draw the next mino
        nextMino.draw(g2);
//draw the pause text
        g2.setColor(Color.green);
        g2.setFont(g2.getFont().deriveFont(80f));
        if ( KeyHandler.pause && gameOver == false){
            x= l_x;
            y=t_y+300;
            g2.drawString("PAUSED",x,y);
            
        }

//gameOver text
        g2.setColor(Color.red);
        g2.setFont(g2.getFont().deriveFont(80f));
        if (gameOver){
            x= l_x;
            y=t_y+300;
            g2.drawString("GAME OVER!!!",x,y);
            GamePanel.music.stop();
            GamePanel.se.play(2,false);
            GamePanel.music.stop();
        }
        
    }
}
