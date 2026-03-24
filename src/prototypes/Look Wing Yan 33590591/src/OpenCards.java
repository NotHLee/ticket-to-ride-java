/*
 I acknowledge the use of ChatGPT (https://chatgpt.com/) to generate code
 and learn how to implement the desired prototype in Java
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

public class OpenCards extends JFrame {

    private String[] cards = {
            "/cards/black.jpg",
            "/cards/blue.jpg",
            "/cards/green.jpg",
            "/cards/locomotive.jpg",
            "/cards/orange.jpg",
            "/cards/pink.jpg",
            "/cards/red.jpg",
            "/cards/white.jpg",
            "/cards/yellow.jpg",
    };
    private JLabel[] cardSlots = new JLabel[5]; // create 5 slots for the cards
    private Random random = new Random();

    public OpenCards() {
        setTitle("Open Cards");
        setSize(1920, 1200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 5)); // 1 row with 5 slots

        for (int i = 0; i < 5; i++){ // loop 5 times
            JLabel slot = new JLabel();
            slot.setHorizontalAlignment(JLabel.CENTER);

            setRandomCard(slot);

            int index = i;

            slot.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) { // makes card change randomly when clicked
                    setRandomCard(cardSlots[index]);
                }
            });

            cardSlots[i] = slot;
            add(slot); // add slot on screen
        }

        setVisible(true);
    }

    private void setRandomCard(JLabel slot){
        int randIdx = random.nextInt(cards.length); // selects random card
        ImageIcon icon = new ImageIcon(getClass().getResource(cards[randIdx])); // get card image
        Image cardImg = icon.getImage().getScaledInstance(275, 170, Image.SCALE_SMOOTH); // scale it nicely
        slot.setIcon(new ImageIcon(cardImg)); // insert image on slot

        // update screen
        slot.revalidate();
        slot.repaint();
    }

    public static void main(String[] args){
        new OpenCards();
    }
}