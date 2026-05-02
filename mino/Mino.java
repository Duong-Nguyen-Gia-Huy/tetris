package mino;

import java.awt.Color;
import java.awt.Graphics2D;
import main.PlayManager;
import main.KeyHandler;

import main.GamePanel;

public class Mino {
    boolean leftCollision=false,rightCollision=false,bottomCollision=false;
    public Block b[] = new Block[4];
    public Block tempB[] = new Block[4];
    int autoDropCounter =0;
    int direction = 1;
    public boolean activate = true;
    public boolean deactivating;
    public int deactivatingCounter=0;









    public void create(Color c) {
        b[0]= new Block(c);
        b[1]= new Block(c);
        b[2]= new Block(c);
        b[3]= new Block(c);
        tempB[0]=new Block(c);
        tempB[1]=new Block(c);
        tempB[2]=new Block(c);
        tempB[3]=new Block(c);

    }
    public void setXY(int x, int y) {}
    public void updateXY(int direction) {
        checkRotateCollision();
        if(leftCollision==false && rightCollision==false && bottomCollision==false)
            {this.direction =direction;
            b[0].x=tempB[0].x;
            b[0].y=tempB[0].y;
            b[1].x=tempB[1].x;
            b[1].y=tempB[1].y;
            b[2].x=tempB[2].x;
            b[2].y=tempB[2].y;
            b[3].x=tempB[3].x;
            b[3].y=tempB[3].y;}
    }
    // rotate
    public void getDirection1() {
        
    }
    public void getDirection2() {
        
    }
    public void getDirection3() {
        
    }
    public void getDirection4() {
        
    }
    public void checkMoveCollision(){
        leftCollision = false;
        rightCollision = false;
        bottomCollision = false;
        //check if it collide another blocks
        checkBlockCollision();
        for ( int i = 0; i< b.length;i++){
            if (b[i].x+ Block.size == PlayManager.r_x){
                rightCollision = true;
            }
        }
        for ( int i = 0; i< b.length;i++){
            if (b[i].x== PlayManager.l_x){
                leftCollision = true;
            }
        }
        
        for ( int i = 0; i< b.length;i++){
            if (b[i].y+ Block.size == PlayManager.b_y){
                bottomCollision = true;
            }
        }
    }
    public void checkRotateCollision(){
        leftCollision = false;
        rightCollision = false;
        bottomCollision = false;
        //check if it collide another blocks
        checkBlockCollision();
        for ( int i = 0; i< b.length;i++){
            if (tempB[i].x+ Block.size > PlayManager.r_x){
                rightCollision = true;
            }
        }
        for ( int i = 0; i< b.length;i++){
            if (tempB[i].x< PlayManager.l_x){
                leftCollision = true;
            }
        }
        for ( int i = 0; i< b.length;i++){
            if (tempB[i].y+ Block.size > PlayManager.b_y){
                bottomCollision = true;
            }
        }
    }
    public void update() {
        if(deactivating){
            deactivating();
        }

if(KeyHandler.down) {
    if(bottomCollision == false){
            b[0].y+=Block.size;
            b[1].y+=Block.size;
            b[2].y+=Block.size;
            b[3].y+=Block.size;
//when moved, reset counter
            autoDropCounter = 0;
        }

            KeyHandler.down = false;

        }
        if(KeyHandler.up ) {
            switch(direction){
            case 1: getDirection2();break;
            case 2: getDirection3();break;
            case 3: getDirection4();break;
            case 4: getDirection1();break;}
//when moved, reset counter

            KeyHandler.up = false;
            GamePanel.se.play(3,false);
        }
        checkMoveCollision();
        if(KeyHandler.left) {

            if( leftCollision == false){
            b[0].x-=Block.size;
            b[1].x-=Block.size;
            b[2].x-=Block.size;
            b[3].x-=Block.size;
            }
//when moved, reset counter

            KeyHandler.left = false;
        }
        if(KeyHandler.right) {

            if (rightCollision == false){
            b[0].x+=Block.size;
            b[1].x+=Block.size;
            b[2].x+=Block.size;
            b[3].x+=Block.size;
            }
//when moved, reset counter

            KeyHandler.right = false;
        }

        if(bottomCollision){
            if ( deactivating == false){
                GamePanel.se.play(4,false);
            }
            deactivating=true;

    }
        else{
        autoDropCounter++;
        if(autoDropCounter == PlayManager.dropInterval) {
            
            b[0].y += Block.size;
            b[1].y += Block.size;
            b[2].y += Block.size;
            b[3].y += Block.size;
            autoDropCounter = 0;
    }}
    }
    //check block collision
    private void checkBlockCollision(){
        for( int i =0; i<PlayManager.staticBlocks.size();i++){
            int targetX = PlayManager.staticBlocks.get(i).x;
            int targetY = PlayManager.staticBlocks.get(i).y;
            //check down
        for (int j=0;j<b.length;j++){
            if(b[j].y+Block.size == targetY && b[j].x == targetX){
                bottomCollision= true;
            }
}           //check left
        for (int j=0;j<b.length;j++){
            if(b[j].x-Block.size == targetX && b[j].y == targetY){
                leftCollision= true;
            }         
}      
            //check right
        for (int j=0;j<b.length;j++){
            if(b[j].x+Block.size == targetX && b[j].y == targetY){
                rightCollision= true;
            }         
}  
}
    }
    private void deactivating() {
            deactivatingCounter++;
            if(deactivatingCounter == 45){
                deactivatingCounter=0;
                checkMoveCollision();
                if(bottomCollision){
                    activate = false;
                }
            }
        }
    public void draw(Graphics2D g2) {
        int margin = 2;
        g2.setColor(b[0].c);
        g2.fillRect(b[0].x+margin, b[0].y+margin, Block.size-(margin*2),Block.size-(margin*2));
        g2.fillRect(b[1].x+margin, b[1].y+margin, Block.size-(margin*2),Block.size-(margin*2));
        g2.fillRect(b[2].x+margin, b[2].y+margin, Block.size-(margin*2),Block.size-(margin*2));
        g2.fillRect(b[3].x+margin, b[3].y+margin, Block.size-(margin*2),Block.size-(margin*2));
    }
}
