package ui;

import decks.FaceUpDisplay;
import decks.TrainCarCardDeck;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.function.IntConsumer;
import javax.swing.BorderFactory;
import javax.swing.JPanel;

/**
 * Panel that contains and displays the deck and face-up train car cards.
 *
 * @author Hao Yang
 */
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
