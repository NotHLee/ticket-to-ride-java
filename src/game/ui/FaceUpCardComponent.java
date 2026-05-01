package ui;

import cards.TrainCarCard;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class FaceUpCardComponent extends JLabel implements MouseListener {

    private final TrainCarCard card;
    private final Runnable onClick;

    public FaceUpCardComponent(TrainCarCard card, int width, int height, Runnable onClick) {
        this.card = card;
        this.onClick = onClick;
        this.setPreferredSize(new Dimension(width, height));
        this.setIcon(CardImages.load(card.getImagePath(), width, height));
        this.setBorder(new LineBorder(UITheme.ACCENT, 2));
        this.setHorizontalAlignment(SwingConstants.CENTER);
        this.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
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
        setBorder(new LineBorder(UITheme.HIGHLIGHT, 3));
    }

    @Override
    public void mouseExited(MouseEvent e) {
        setBorder(new LineBorder(UITheme.ACCENT, 2));
    }
}
