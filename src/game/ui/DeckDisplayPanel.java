package ui;

import decks.FaceUpDisplay;
import decks.TrainCarCardDeck;
import listeners.FaceUpDisplayListener;
import listeners.TrainCarDeckListener;

import javax.swing.*;
import java.awt.*;
import java.util.function.IntConsumer;

public class DeckDisplayPanel extends JPanel {

    private final FaceUpDisplayPanel faceUpDisplayPanel;
    private final TrainCarCardDeckPanel trainCarCardDeckPanel;

    public DeckDisplayPanel(FaceUpDisplay faceUpDisplay,
                            TrainCarCardDeck trainCarCardDeck,
                            IntConsumer onFaceUpClicked,
                            Runnable onDeckClicked) {
        this.setPreferredSize(new Dimension(1400, 175));
        this.setBackground(UITheme.PANEL_BG);
        this.setLayout(new BorderLayout(10, 0));
        this.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        faceUpDisplayPanel = new FaceUpDisplayPanel(faceUpDisplay, onFaceUpClicked);
        faceUpDisplayPanel.setBorder(UITheme.titledBorder("Face Up Cards"));
        faceUpDisplayPanel.setBackground(UITheme.PANEL_BG);

        trainCarCardDeckPanel = new TrainCarCardDeckPanel(trainCarCardDeck, onDeckClicked);
        trainCarCardDeckPanel.setBorder(UITheme.titledBorder("Draw Pile"));
        trainCarCardDeckPanel.setBackground(UITheme.PANEL_BG);
        trainCarCardDeckPanel.setPreferredSize(new Dimension(180, 60));

        add(faceUpDisplayPanel, BorderLayout.CENTER);
        add(trainCarCardDeckPanel, BorderLayout.EAST);
    }

    public FaceUpDisplayPanel getFaceUpDisplayPanel() {
        return faceUpDisplayPanel;
    }

    public TrainCarCardDeckPanel getTrainCarCardDeckPanel() {
        return trainCarCardDeckPanel;
    }

}
