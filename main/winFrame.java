package main;
import javax.swing.JFrame;
public class winFrame extends JFrame{
    GamePanel panel;

    winFrame() {
        panel = new GamePanel();
        
        this.add(panel);
        this.pack();

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setTitle("Tetris game");

        this.setLocationRelativeTo(null);
        this.setVisible(true);
        

        panel.launchGame();
    }
}
