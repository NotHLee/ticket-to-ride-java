package ui;

import cards.TrainCarCard;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

/**
 * A UI component that displays a specific face-up train car card and handles click events.
 *
 * @author Hao Yang
 */
public class FaceUpCardComponent extends JLabel implements MouseListener {

    private final Runnable onClick;

    /**
     * Constructs a {@code FaceUpCardComponent} with the given card, dimensions, and click handler.
     *
     * @param card the train car card to display in this component
     * @param width the preferred width of this component
     * @param height the preferred height of this component
     * @param onClick a {@code Runnable} executed when this component is clicked
     */
    public FaceUpCardComponent(TrainCarCard card, int width, int height, Runnable onClick) {
        this.onClick = onClick;
        this.setPreferredSize(new Dimension(width, height));
        this.setIcon(CardImages.iconFor(card, width, height));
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
