package ui;

import decks.FaceUpDisplay;
import decks.TrainCarDeck;

import javax.swing.*;
import java.awt.*;
import java.util.function.IntConsumer;

public class DeckDisplayPanel extends JPanel {

    public DeckDisplayPanel(FaceUpDisplay faceUpDisplay,
                            TrainCarDeck trainCarDeck,
                            IntConsumer onFaceUpClicked,
                            Runnable onDeckClicked,
                            Runnable onDestinationClicked) {
        this.setPreferredSize(new Dimension(1000, 170));
        this.setBackground(new Color(145, 177, 97));

        add(new JLabel("Deck"));
        add(new FaceUpDisplayPanel(faceUpDisplay, onFaceUpClicked));
        add(new TrainCarCardDeckPanel(trainCarDeck, onDeckClicked));

        JButton drawDest = new JButton("Draw Destination Card");
        drawDest.addActionListener(e -> onDestinationClicked.run());
        add(drawDest);
    }
}