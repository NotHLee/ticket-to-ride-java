import javax.swing.*;

public class GameFrame extends JFrame{

    GameFrame(){
        this.add(new DrawCard());
        this.setTitle("Ticket To Ride");

        this.setSize(400,300);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.add(new DrawCard());
        this.setVisible(true);
    }

}
