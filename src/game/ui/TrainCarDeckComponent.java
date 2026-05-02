package ui;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class TrainCarDeckComponent extends JLabel implements MouseListener{

    private final Runnable onClick;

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

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        this.onClick.run();
    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        setBackground(UITheme.ACCENT_LIGHT);
        setBorder(new LineBorder(UITheme.HIGHLIGHT, 3));
    }

    @Override
    public void mouseExited(MouseEvent e) {
        setBackground(UITheme.ACCENT);
        setBorder(new LineBorder(UITheme.ACCENT.darker(), 3));
    }
}
