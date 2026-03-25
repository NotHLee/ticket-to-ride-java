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
    private JButton[] cardSlots = new JButton[5]; // create 5 slots for the cards
    private Random random = new Random();

    public OpenCards() {
        setTitle("Open Cards");
        setSize(1920, 1200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 5, 10, 10)); // 1 row with 5 slots

        for (int i = 0; i < 5; i++){ // loop 5 times
            add(createSlot());
        }

        setVisible(true);
    }

    private void setRandomCard(JButton slot){
        int randIdx = random.nextInt(cards.length); // selects random card
        ImageIcon icon = new ImageIcon(getClass().getResource(cards[randIdx])); // get card image
        Image cardImg = icon.getImage().getScaledInstance(275, 170, Image.SCALE_SMOOTH); // scale it nicely
        slot.setIcon(new ImageIcon(cardImg)); // insert image on slot

        slot.setContentAreaFilled(false);
        slot.setBorderPainted(false);
        slot.setFocusPainted(false);

        // update screen
        slot.revalidate();
        slot.repaint();
    }

    private JButton createSlot(){
        JButton slot = new JButton();
        slot.setHorizontalAlignment(JButton.CENTER);

        setRandomCard(slot);

        // makes card change randomly when clicked
        slot.addActionListener(e -> setRandomCard(slot));

        return slot;
    }

    public static void main(String[] args){
        new OpenCards();
    }
}