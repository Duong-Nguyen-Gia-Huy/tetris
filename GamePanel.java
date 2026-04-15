import java.awt.*;
// import java.awt.event.*;
import javax.swing.*;

public class GamePanel extends JPanel implements Runnable{
    //general information
    final int PANEL_WIDTH = 1280;
    final int PANEL_HEIGHT = 720;
    final int FPS = 60;

    PlayManager pn;
    Thread gameThread;
    Timer timer;


    int x = 0;
    int y = 0;
    GamePanel(){
        this.setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        this.setBackground(Color.black);
        this.setLayout(null);
    }
    public void launchGame(){
        gameThread = new Thread(this);
        gameThread.start();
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

    }
    public void paintComponent(Graphics g){
        
    }
}
