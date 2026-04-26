import javax.swing.*;
import java.awt.*;

public class Application {
    public static void main(String[] args){
        JFrame frame = new JFrame("Game");
        GameUI gameUI = new GameUI();

        frame.setLayout(new BorderLayout());

        frame.add(gameUI, BorderLayout.CENTER);
        frame.setSize(1920, 1200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //terminate program when close window
        frame.setVisible(true);
    }
}
