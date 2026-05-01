package ui;

import actors.Player;
import board.Route;
import cards.TrainCarCard;

import enums.CardColour;
import interfaces.RouteChoiceHandler;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SwingRouteChoiceHandler implements RouteChoiceHandler {

    public SwingRouteChoiceHandler() {
    }

    @Override
    public Map<Color, Integer> chooseCardsToSpend(Player player, Route route) {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        Map<CardColour, Integer> hand = player.getTrainCarCards();

        int[] colourCount = {0};
        int[] wildCount = {0};

        // --- COLOUR SELECTION ---
        JComboBox<Color> colourPicker = null;
        Color chosenColour = route.getColour();

        if (route.isWild()) {
            // grey route → user picks colour

            colourPicker = new JComboBox<>();

            for (CardColour c : hand.keySet()) {
                //if (!c.equals(Color.GRAY)) {
                    colourPicker.addItem(c.getColor());
                //}
            }

            panel.add(new JLabel("Choose colour:"));
            panel.add(colourPicker);

        } else {
            // coloured route → fixed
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

        JComboBox<Color> finalColourPicker = colourPicker;
        plusC.addActionListener(e -> {
            Color c = (finalColourPicker != null)
                    ? (Color) finalColourPicker.getSelectedItem()
                    : route.getColour();

            int owned = hand.getOrDefault(c, 0);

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

        int wildOwned = hand.getOrDefault(Color.GRAY, 0);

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
        Map<Color, Integer> output = new HashMap<>();

        Color finalColour = (route.getColour().equals(Color.GRAY))
                ? (Color) colourPicker.getSelectedItem()
                : route.getColour();

        if (colourCount[0] > 0) {
            output.put(finalColour, colourCount[0]);
        }

        if (wildCount[0] > 0) {
            output.put(Color.GRAY, wildCount[0]);
        }

        return output;
    }
    private JPanel createCounter(String label, int max, int[] countHolder) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel countLabel = new JLabel("0");
        JButton minus = new JButton("-");
        JButton plus = new JButton("+");

        minus.addActionListener(e -> {
            if (countHolder[0] > 0) {
                countHolder[0]--;
                countLabel.setText(String.valueOf(countHolder[0]));
            }
        });

        plus.addActionListener(e -> {
            if (countHolder[0] < max) {
                countHolder[0]++;
                countLabel.setText(String.valueOf(countHolder[0]));
            }
        });

        row.add(new JLabel(label + " (have " + max + "): "));
        row.add(minus);
        row.add(countLabel);
        row.add(plus);
        return row;
    }

    private String getColourName(Color colour) {
        if (colour.equals(Color.BLUE)) return "BLUE";
        if (colour.equals(Color.GREEN)) return "GREEN";
        if (colour.equals(Color.BLACK)) return "BLACK";
        if (colour.equals(Color.PINK)) return "PINK";
        if (colour.equals(Color.YELLOW)) return "YELLOW";
        if (colour.equals(Color.ORANGE)) return "ORANGE";
        if (colour.equals(Color.GRAY)) return "WILD";
        return "UNKNOWN";
    }

}