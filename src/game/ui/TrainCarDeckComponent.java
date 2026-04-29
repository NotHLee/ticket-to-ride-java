package ui;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class TrainCarDeckComponent extends JLabel implements MouseListener{

    private final Runnable onClick;

    public TrainCarDeckComponent(Runnable onClick) {
        this.onClick = onClick;
     //   super("?", SwingConstants.CENTER);
        setPreferredSize(new Dimension(200, 300));
        setOpaque(true);
        setBackground(Color.WHITE);
        setForeground(Color.BLACK);
        setBorder(new LineBorder(Color.BLACK, 2));
        setFont(getFont().deriveFont(Font.BOLD, 80f));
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

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
