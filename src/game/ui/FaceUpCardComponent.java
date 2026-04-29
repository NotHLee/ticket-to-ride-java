package ui;

import cards.TrainCarCard;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class FaceUpCardComponent extends JLabel implements MouseListener {

    private final TrainCarCard card;
    private final Runnable onClick;

    public FaceUpCardComponent(TrainCarCard card, Runnable onClick) {
        this.card = card;
        this.onClick = onClick;
        this.setPreferredSize(new Dimension(200, 300));
        this.setBackground(card.getColour());
        this.setOpaque(true);
        this.addMouseListener(this);
    }


    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        onClick.run();
    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
