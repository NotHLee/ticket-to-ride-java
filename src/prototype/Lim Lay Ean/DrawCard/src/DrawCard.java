import javax.swing.*;
import java.awt.*;
import java.util.Random;


public class DrawCard extends JPanel {
    private Random random = new Random();
    private String[] cardImages = {"cards/black.jpeg",
            "cards/Blue.jpeg",
            "cards/Green.jpeg",
            "cards/Locomotive.jpeg",
            "cards/Orange.jpeg",
            "cards/Red.jpeg",
            "cards/Yellow.jpeg"};

    private JPanel handPanel;


    public DrawCard(){
        setLayout(new BorderLayout());
        handPanel = new JPanel();
        this.add(handPanel,BorderLayout.CENTER);
        JButton drawButton = new JButton("Draw Card");

        this.add(drawButton,BorderLayout.SOUTH);



        drawButton.addActionListener(e->drawCard());

    }

    private void drawCard(){
        int index = random.nextInt(cardImages.length);
        ImageIcon icon = new ImageIcon(getClass().getResource(cardImages[index]));        JLabel cardLabel = new JLabel(icon);

        handPanel.add(cardLabel);
        handPanel.revalidate();


    }

}
