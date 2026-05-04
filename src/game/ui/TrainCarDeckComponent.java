package ui;

import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

/**
 * A component representing the visual deck for train car cards.
 *
 * @author Hao Yang
 */
public class TrainCarDeckComponent extends JLabel implements MouseListener{

    private final Runnable onClick;

    /**
     * Constructs a new TrainCarDeckComponent.
     *
     * @param onClick the action to perform when the component is clicked
     */
    public TrainCarDeckComponent(Runnable onClick) {
        super("DRAW", SwingConstants.CENTER);
        this.onClick = onClick;
        setPreferredSize(new Dimension(130, 125));
        setOpaque(true);
        setBackground(UITheme.ACCENT);
        setForeground(UITheme.TEXT_LIGHT);
        setBorder(new LineBorder(UITheme.ACCENT.darker(), 3));
        setFont(new Font("Arial", Font.BOLD, 24));
        setHorizontalAlignment(SwingConstants.CENTER);
        setVerticalAlignment(SwingConstants.CENTER);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        this.addMouseListener(this);
    }

    /**
     * Invoked when the mouse button has been clicked (pressed and released) on a component.
     *
     * @param e the event to be processed
     */
    @Override
    public void mouseClicked(MouseEvent e) {

    }

    /**
     * Invoked when a mouse button has been pressed on a component.
     *
     * @param e the event to be processed
     */
    @Override
    public void mousePressed(MouseEvent e) {
        this.onClick.run();
    }

    /**
     * Invoked when a mouse button has been released on a component.
     *
     * @param e the event to be processed
     */
    @Override
    public void mouseReleased(MouseEvent e) {

    }

    /**
     * Invoked when the mouse enters a component.
     *
     * @param e the event to be processed
     */
    @Override
    public void mouseEntered(MouseEvent e) {
        setBackground(UITheme.ACCENT_LIGHT);
        setBorder(new LineBorder(UITheme.HIGHLIGHT, 3));
    }

    /**
     * Invoked when the mouse exits a component.
     *
     * @param e the event to be processed
     */
    @Override
    public void mouseExited(MouseEvent e) {
        setBackground(UITheme.ACCENT);
        setBorder(new LineBorder(UITheme.ACCENT.darker(), 3));
    }
}
