package ui;

import actors.Player;
import board.Route;
import cards.TrainCarCard;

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

        panel.add(new JLabel("Route: " + route.getCity1().getName()
                + " → " + route.getCity2().getName()));
        panel.add(new JLabel("Length: " + route.getLength()));
        panel.add(new JLabel("───────────────"));

        Map<Color, Integer> cardCounts = player.getTrainCarCards();
        int wildOwned = cardCounts.getOrDefault(Color.GRAY, 0);

        int[] colourCount = {0};
        int[] wildCount = {0};

        if (Color.GRAY == route.getColour()) {
            // Grey route — dropdown with color names
            panel.add(new JLabel("Choose colour to use:"));

            ArrayList<Color> available = new ArrayList<>();
            for (Color colour : cardCounts.keySet()) {
                if (!colour.equals(Color.GRAY) && cardCounts.get(colour) > 0) {
                    available.add(colour);
                }
            }

            String[] colourNames = new String[available.size()];
            for (int i = 0; i < available.size(); i++) {
                colourNames[i] = getColourName(available.get(i));
            }

            JComboBox<String> colourPicker = new JComboBox<>(colourNames);
            panel.add(colourPicker);
            panel.add(new JLabel("───────────────"));

            int initialOwned = available.isEmpty() ? 0 : cardCounts.getOrDefault(available.get(0), 0);
            JPanel colourCounterPanel = createCounter(colourNames.length > 0 ? colourNames[0] : "None", initialOwned, colourCount);
            panel.add(colourCounterPanel);
            panel.add(createCounter("WILD", wildOwned, wildCount));

            colourPicker.addActionListener(e -> {
                int selectedIndex = colourPicker.getSelectedIndex();
                Color selected = available.get(selectedIndex);
                int owned = cardCounts.getOrDefault(selected, 0);
                colourCount[0] = 0;

                colourCounterPanel.removeAll();
                JLabel label = new JLabel(colourNames[selectedIndex] + " (have " + owned + "): ");
                JLabel countLabel = new JLabel("0");
                JButton minus = new JButton("-");
                JButton plus = new JButton("+");

                minus.addActionListener(ev -> {
                    if (colourCount[0] > 0) {
                        colourCount[0]--;
                        countLabel.setText(String.valueOf(colourCount[0]));
                    }
                });

                plus.addActionListener(ev -> {
                    if (colourCount[0] < owned) {
                        colourCount[0]++;
                        countLabel.setText(String.valueOf(colourCount[0]));
                    }
                });

                colourCounterPanel.add(label);
                colourCounterPanel.add(minus);
                colourCounterPanel.add(countLabel);
                colourCounterPanel.add(plus);
                colourCounterPanel.revalidate();
                colourCounterPanel.repaint();
            });

            // Validate loop
            while (true) {
                int result = JOptionPane.showConfirmDialog(null, panel, "Claim Route", JOptionPane.OK_CANCEL_OPTION);
                if (result != JOptionPane.OK_OPTION) return null;

                if (colourCount[0] + wildCount[0] != route.getLength()) {
                    JOptionPane.showMessageDialog(null, "Must use exactly " + route.getLength() + " cards!");
                    continue;
                }

                Map<Color, Integer> selectedCards = new HashMap<>();
                Color chosenColour = available.get(colourPicker.getSelectedIndex());
                if (colourCount[0] > 0) selectedCards.put(chosenColour, colourCount[0]);
                if (wildCount[0] > 0) selectedCards.put(Color.GRAY, wildCount[0]);
                return selectedCards;
            }

        } else {
            // Coloured route — just show route colour and wild
            Color routeColour = route.getColour();
            int colourOwned = cardCounts.getOrDefault(routeColour, 0);

            panel.add(createCounter(getColourName(routeColour), colourOwned, colourCount));
            panel.add(createCounter("WILD", wildOwned, wildCount));

            while (true) {
                int result = JOptionPane.showConfirmDialog(null, panel, "Claim Route", JOptionPane.OK_CANCEL_OPTION);
                if (result != JOptionPane.OK_OPTION) return null;

                if (colourCount[0] + wildCount[0] != route.getLength()) {
                    JOptionPane.showMessageDialog(null, "Must use exactly " + route.getLength() + " cards!");
                    continue;
                }

                Map<Color, Integer> selectedCards = new HashMap<>();
                if (colourCount[0] > 0) selectedCards.put(routeColour, colourCount[0]);
                if (wildCount[0] > 0) selectedCards.put(Color.GRAY, wildCount[0]);
                return selectedCards;
            }
        }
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