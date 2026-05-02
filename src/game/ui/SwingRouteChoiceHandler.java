package ui;

import actors.Player;
import board.Route;
import cards.TrainCarCard;
import enums.CardColour;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A class representing the ui for player to pick the cards they want to use to claim a route
 */
public class SwingRouteChoiceHandler {
    /**
     * a constructor for SwingRouteChoiceHandler
     */
    public SwingRouteChoiceHandler() {
    }

    /**
     * a method that shows the ui for the player to pick which colour of cards they want to use to claim the route
     * @param player player claiming the route
     * @return a hash map of cards selected
     */
    public Map<CardColour, Integer> chooseCardsToSpend(Player player) {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        Map<CardColour, List<TrainCarCard>> hand = player.getTrainCarCards();

        Map<CardColour, Integer> selectedCounts = new HashMap<>();



        // --- CREATE ROW FOR EACH COLOUR ---
        for (CardColour colour : hand.keySet()) {

            int owned = hand.get(colour).size();
            if (owned == 0) continue;


            JPanel row = new JPanel(new FlowLayout());

            JLabel label = new JLabel(colour + ": 0 / " + owned);
            JButton minus = new JButton("-");
            JButton plus = new JButton("+");

            final int[] count = {0};

            minus.addActionListener(e -> {
                if (count[0] > 0) {
                    count[0]--;
                    label.setText(colour + ": " + count[0] + " / " + owned);
                    selectedCounts.put(colour, count[0]);
                }
            });

            plus.addActionListener(e -> {
                if (count[0] < owned) {
                    count[0]++;
                    label.setText(colour + ": " + count[0] + " / " + owned);
                    selectedCounts.put(colour, count[0]);
                }
            });

            //row.add(new JLabel(colour.toString()));
            row.add(minus);
            row.add(label);
            row.add(plus);

            panel.add(row);
        }

        // --- SHOW DIALOG ---
        int result = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Choose Cards",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return null;

        // remove zero entries
        selectedCounts.entrySet().removeIf(e -> e.getValue() == 0);

        return selectedCounts;
    }
}