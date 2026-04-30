package ui;

import actions.DrawDestinationCardAction;
import actions.DrawFromDeckAction;
import decks.FaceUpDisplay;
import decks.TrainCarDeck;
import interfaces.TicketChoiceHandler;

import javax.swing.*;
import java.awt.*;
import java.util.function.IntConsumer;

public class DeckDisplayPanel extends JPanel {

    private final FaceUpDisplayPanel faceUpDisplayPanel;
    private final TrainCarCardDeckPanel trainCarCardDeckPanel;
    public DeckDisplayPanel(FaceUpDisplay faceUpDisplay,
                            TrainCarDeck trainCarDeck,

                            IntConsumer onFaceUpClicked,
                            Runnable onDeckClicked,
                            Runnable onDestinationClicked) {
        this.setPreferredSize(new Dimension(1000, 170));
        this.setBackground(new Color(145, 177, 97));



        add(new JLabel("Deck"));
        faceUpDisplayPanel = new FaceUpDisplayPanel(faceUpDisplay, onFaceUpClicked);
        trainCarCardDeckPanel = new TrainCarCardDeckPanel(trainCarDeck, onDeckClicked);
        add(faceUpDisplayPanel);
        add(trainCarCardDeckPanel);

        JButton drawDest = new JButton("Draw Destination Card");
        drawDest.addActionListener(e -> onDestinationClicked.run());
        add(drawDest);
    }

    public FaceUpDisplayPanel getFaceUpDisplayPanel() {
        return faceUpDisplayPanel;
    }

    public TrainCarCardDeckPanel getTrainCarCardDeckPanel() {

        return trainCarCardDeckPanel;
    }
}