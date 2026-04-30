package ui;

import cards.TrainCarCard;

import javax.swing.*;
import java.awt.*;
import java.util.function.IntConsumer;

public class DeckDisplayPanel extends JPanel {

    private TrainCarCard[] faceUpCards;
    private boolean deckEmpty;
    private final IntConsumer onFaceUpDisplayClick;
    private final Runnable onTrainCarCardDeckClick;
    private final Runnable onDestinationTicketDeckClick;

    public DeckDisplayPanel(
            TrainCarCard[] faceUpCards,
            boolean deckEmpty,
            IntConsumer onFaceUpDisplayClick,
            Runnable onTrainCarCardDeckClick,
            Runnable onDestinationTicketDeckClick
    ) {
        this.setPreferredSize(new Dimension(1000, 170));
        this.setBackground(new Color(145, 177, 97));
        this.faceUpCards = faceUpCards;
        this.deckEmpty = deckEmpty;
        this.onFaceUpDisplayClick = onFaceUpDisplayClick;
        this.onTrainCarCardDeckClick = onTrainCarCardDeckClick;
        this.onDestinationTicketDeckClick = onDestinationTicketDeckClick;
        build();
    }

    public void render(TrainCarCard[] faceUpCards, boolean deckEmpty) {
        this.faceUpCards = faceUpCards;
        this.deckEmpty = deckEmpty;
        removeAll();
        build();
        revalidate();
        repaint();
    }

    private void build() {
        add(new JLabel("Deck"));
        for (int i = 0; i < faceUpCards.length; i++) {
            final int cardIndex = i;
            if (faceUpCards[i] != null) {
                add(new FaceUpCardComponent(
                        faceUpCards[i],
                        () -> onFaceUpDisplayClick.accept(cardIndex)
                ));
            }
        }
        if (!deckEmpty) {
            add(new TrainCarDeckComponent(onTrainCarCardDeckClick));
        }

        JButton drawDest = new JButton("Draw Destination Card");
        drawDest.addActionListener(e -> onDestinationTicketDeckClick.run());
        add(drawDest);
    }
}