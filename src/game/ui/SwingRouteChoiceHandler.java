package ui;

import actors.Player;
import board.Route;

import cards.TrainCarCard;
import enums.CardColour;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

public class SwingRouteChoiceHandler {

    public SwingRouteChoiceHandler() {
    }


    public Map<CardColour, Integer> chooseCardsToSpend(Player player, Route route) {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        Map<CardColour, List<TrainCarCard>> hand = player.getTrainCarCards();

        final int[] colourCount = {0};
        final int[] wildCount = {0};

        // --- COLOUR SELECTION ---
        JComboBox<CardColour> colourPicker;

        //render all player coloyr

        if (route.isWild()) {
            colourPicker = new JComboBox<>();
            for (CardColour c : hand.keySet()) {
                if (c != CardColour.GREY && !hand.get(c).isEmpty()) {
                    colourPicker.addItem(c);
                }
            }

            panel.add(new JLabel("Choose colour:"));
            panel.add(colourPicker);

        } else {
            colourPicker = null;
            panel.add(new JLabel("Colour: " + route.getColour()));
        }

        panel.add(new JLabel("────────────"));

        // --- COLOUR COUNTER ---
        JPanel colourRow = new JPanel(new FlowLayout());

        JLabel colourLabel = new JLabel("Colour: 0");
        JButton minusC = new JButton("-");
        JButton plusC = new JButton("+");

        minusC.addActionListener(e -> {
            if (colourCount[0] > 0) {
                colourCount[0]--;
                colourLabel.setText("Colour: " + colourCount[0]);
            }
        });

        plusC.addActionListener(e -> {
            CardColour selected =
                    (colourPicker != null && colourPicker.getSelectedIndex() >= 0)
                            ? colourPicker.getItemAt(colourPicker.getSelectedIndex())
                            : route.getColour();

            int owned = hand.getOrDefault(selected, new ArrayList<>()).size();

            if (colourCount[0] < owned) {
                colourCount[0]++;
                colourLabel.setText("Colour: " + colourCount[0]);
            }
        });

        colourRow.add(minusC);
        colourRow.add(colourLabel);
        colourRow.add(plusC);
        panel.add(colourRow);

        // --- WILD COUNTER ---
        JPanel wildRow = new JPanel(new FlowLayout());

        JLabel wildLabel = new JLabel("WILD: 0");
        JButton minusW = new JButton("-");
        JButton plusW = new JButton("+");

        int wildOwned = hand.getOrDefault(CardColour.GREY, new ArrayList<>()).size();

        minusW.addActionListener(e -> {
            if (wildCount[0] > 0) {
                wildCount[0]--;
                wildLabel.setText("WILD: " + wildCount[0]);
            }
        });

        plusW.addActionListener(e -> {
            if (wildCount[0] < wildOwned) {
                wildCount[0]++;
                wildLabel.setText("WILD: " + wildCount[0]);
            }
        });

        wildRow.add(minusW);
        wildRow.add(wildLabel);
        wildRow.add(plusW);
        panel.add(wildRow);

        // --- SHOW DIALOG ---
        int result = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Choose Cards",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return null;

        // --- BUILD RESULT ---
        Map<CardColour, Integer> output = new HashMap<>();

        CardColour finalColour =
                route.isWild()
                        ? (colourPicker != null && colourPicker.getSelectedIndex() >= 0
                        ? colourPicker.getItemAt(colourPicker.getSelectedIndex())
                        : null)
                        : route.getColour();

        if (finalColour != null && colourCount[0] > 0) {
            output.put(finalColour, colourCount[0]);
        }

        if (wildCount[0] > 0) {
            output.put(CardColour.GREY, wildCount[0]);
        }

        return output;
    }
}