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

    /**
     * Builds the bottom strip holding the face-up cards and the draw pile.
     *
     * @param faceUpDisplay    the face-up display model
     * @param trainCarCardDeck the blind draw deck model
     * @param onFaceUpClicked  callback invoked with the index of a clicked face-up card
     * @param onDeckClicked    callback invoked when the draw pile is clicked
     */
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

    /**
     * @return the face-up cards sub-panel
     */
    public FaceUpDisplayPanel getFaceUpDisplayPanel() {
        return faceUpDisplayPanel;
    }

    /**
     * @return the draw pile sub-panel
     */
    public TrainCarCardDeckPanel getTrainCarCardDeckPanel() {
        return trainCarCardDeckPanel;
    }

}
