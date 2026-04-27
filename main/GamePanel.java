package main;
import java.awt.*;
import java.io.File;

import javax.imageio.ImageIO;
// import java.awt.event.*;
import javax.swing.*;



public class GamePanel extends JPanel implements Runnable{
    // tao 
    
    //general information
    final static int PANEL_WIDTH = 1280;
    final static int PANEL_HEIGHT = 720;
    final int FPS = 60;

    PlayManager pm;
    public static Sound music = new Sound();
    public static Sound se = new Sound();
    Thread gameThread;
    Timer timer;
//add images
    private Image backgroundImage;
    private Image backgroundGif;
    private Image tetrislogo;
//button

    int x = 0;
    int y = 0;
    GamePanel(){
        
        try {
            backgroundImage = ImageIO.read(new File("images/darkbackground.jpg"));
            tetrislogo = ImageIO.read(new File("images/logo.png"));
            ImageIcon gifIcon = new ImageIcon("images/background.gif");
            backgroundGif = gifIcon.getImage();
        } catch (Exception e) {
            System.out.println("Lỗi load ảnh: " + e.getMessage());
        }
        //add background image
        this.setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        this.setBackground(Color.black);
        this.setLayout(null);

        //implements KeyListener
        this.addKeyListener(new KeyHandler());
        this.setFocusable(true);


        pm=new PlayManager();
    }


    public void launchGame(){
        gameThread = new Thread(this);
        gameThread.start();

        music.play(0,true);
        music.loop();
    } 
    @Override
    public void run(){
        //game loop
        double drawInterval = 1000000000/FPS;
        double delta =0;
        long lastTime = System.nanoTime();
        long currentTime;

        while(gameThread != null) {

            currentTime = System.nanoTime();
            delta += ( currentTime - lastTime)/ drawInterval;
            lastTime = currentTime;

            if(delta >=1){
                update();
                repaint();
                delta--;
            }
        }

    }
    private void update() {
        if(KeyHandler.pause == false && pm.gameOver==false){
        pm.update();
        }
    }
    public void paintComponent(Graphics g){
        super.paintComponent(g);


        Graphics2D g2 = (Graphics2D) g;
            g2.drawImage(backgroundImage, 0, 0, PANEL_WIDTH, PANEL_HEIGHT, null);
            g2.drawImage( tetrislogo,67,PlayManager.t_y,300,100,null);
            g2.drawImage(backgroundGif, PlayManager.l_x, PlayManager.t_y, 360, 600, null);
        pm.draw(g2);
        
    }
}
