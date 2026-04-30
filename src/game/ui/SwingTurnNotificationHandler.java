package ui;

import actors.Player;
import interfaces.TurnNotificationHandler;

import javax.swing.*;

public class SwingTurnNotificationHandler implements TurnNotificationHandler {
    private JFrame parentFrame;
    public SwingTurnNotificationHandler(JFrame parentFrame){
        this.parentFrame = parentFrame;
    }
    @Override
    public void notifyTurnChange(Player player) {
        JOptionPane.showMessageDialog(
                parentFrame,
                player.getName()+"'s turn!",
                "Next Turn",
                JOptionPane.INFORMATION_MESSAGE

        );



    }
}
