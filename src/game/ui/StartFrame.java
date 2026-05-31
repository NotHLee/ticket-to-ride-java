package ui;

import enums.TrainColour;
import factory.GameFactory;
import factory.MapOption;
import factory.PlayerConfig;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListCellRenderer;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import java.awt.image.BufferedImage;

/**
 * Start screen. The user picks a map version, adds between 2 and 5 player
 * rows, picks each player's name and TrainColour, then clicks Start Game.
 * On valid input the GameFactory for the chosen version is built with the
 * chosen PlayerConfigs and the GameFrame is shown.
 */
public class StartFrame extends JFrame {

    private static final int MIN_PLAYERS = 2;
    private static final int MAX_PLAYERS = 5;
    private static final Color BACKGROUND = new Color(223, 214, 192);
    private static final Color ERROR_COLOUR = new Color(170, 30, 30);

    // TODO: in this sprint's implementation, we hardcode it here. however, it is a better solution to save it into a json
    // and read it dynamically too.
    private final List<MapOption> MAPS = List.of(
            new MapOption("London", "/maps/london.json"),
            new MapOption("Demo",   "/maps/demo.json")
    );
    private final JComboBox<MapOption> mapCombo = new JComboBox<>(MAPS.toArray(new MapOption[0]));

    private final List<PlayerRow> rows = new ArrayList<>();
    private final JPanel rowsPanel = new JPanel();
    private final JButton addBtn = new JButton("+ Add Player");
    private final JButton removeBtn = new JButton("− Remove");
    private final JLabel errorLabel = new JLabel(" ");

    /**
     * Builds the start screen: map selector, the add/remove player controls,
     * and the footer, then seeds the minimum number of player rows.
     */
    public StartFrame() {
        setTitle("Ticket To Ride");
        setSize(1100, 800);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BACKGROUND);

        add(buildHeader(), BorderLayout.NORTH);
        add(buildCenter(), BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);

        // Seed with the minimum number of player rows.
        for (int i = 0; i < MIN_PLAYERS; i++) addRow();

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // ---- layout ----

    /**
     * Builds the centered title banner shown across the top of the screen.
     *
     * @return the header component
     */
    private JComponent buildHeader() {
        JLabel title = new JLabel("Ticket To Ride", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 36f));
        title.setBorder(javax.swing.BorderFactory.createEmptyBorder(40, 0, 20, 0));
        title.setOpaque(true);
        title.setBackground(BACKGROUND);
        return title;
    }

    /**
     * Builds the central column: the map selector, the player rows, the
     * add/remove buttons, and the error label.
     *
     * @return the center component
     */
    private JComponent buildCenter() {
        rowsPanel.setLayout(new BoxLayout(rowsPanel, BoxLayout.Y_AXIS));
        rowsPanel.setOpaque(false);

        JPanel addRemoveBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 8));
        addRemoveBar.setOpaque(false);
        addBtn.setFocusable(false);
        removeBtn.setFocusable(false);
        addBtn.addActionListener(e -> { addRow(); refreshControls(); });
        removeBtn.addActionListener(e -> { removeRow(); refreshControls(); });
        addRemoveBar.add(addBtn);
        addRemoveBar.add(removeBtn);

        errorLabel.setForeground(ERROR_COLOUR);
        errorLabel.setHorizontalAlignment(SwingConstants.CENTER);
        errorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel mapRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        mapRow.setOpaque(false);
        JLabel mapLabel = new JLabel("Map:");
        mapLabel.setFont(mapLabel.getFont().deriveFont(Font.BOLD, 14f));
        mapCombo.setPreferredSize(new Dimension(220, 32));
        mapRow.add(mapLabel);
        mapRow.add(mapCombo);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setOpaque(false);
        center.add(Box.createVerticalGlue());
        center.add(wrapCentered(mapRow));
        center.add(Box.createVerticalStrut(16));
        center.add(wrapCentered(rowsPanel));
        center.add(Box.createVerticalStrut(8));
        center.add(wrapCentered(addRemoveBar));
        center.add(Box.createVerticalStrut(4));
        center.add(errorLabel);
        center.add(Box.createVerticalGlue());
        return center;
    }

    /**
     * Builds the footer containing the Start Game button.
     *
     * @return the footer component
     */
    private JComponent buildFooter() {
        JButton start = new JButton("Start Game");
        start.setFocusable(false);
        start.setFont(start.getFont().deriveFont(Font.BOLD, 18f));
        start.setPreferredSize(new Dimension(220, 56));
        start.addActionListener(e -> onStart());

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 24));
        footer.setOpaque(false);
        footer.add(start);
        return footer;
    }

    /**
     * Wraps a component in a panel that keeps it horizontally centered.
     *
     * @param c component to center
     * @return a panel containing {@code c}, centered
     */
    private JPanel wrapCentered(JComponent c) {
        JPanel wrap = new JPanel(new GridBagLayout());
        wrap.setOpaque(false);
        wrap.add(c, new GridBagConstraints());
        return wrap;
    }

    // ---- row management ----

    /**
     * Adds a new player row (up to {@link #MAX_PLAYERS}), defaulting its colour
     * to the first one not already taken.
     */
    private void addRow() {
        if (rows.size() >= MAX_PLAYERS) return;
        PlayerRow row = new PlayerRow(rows.size() + 1, defaultColourFor(rows.size()));
        rows.add(row);
        rowsPanel.add(row);
        rowsPanel.add(Box.createVerticalStrut(6));
        revalidate();
        repaint();
    }

    /**
     * Removes the last player row (down to {@link #MIN_PLAYERS}), along with the
     * spacing strut beneath it.
     */
    private void removeRow() {
        if (rows.size() <= MIN_PLAYERS) return;
        rows.removeLast();
        // The row panel and the strut below it -> two components per row.
        int components = rowsPanel.getComponentCount();
        rowsPanel.remove(components - 1);
        rowsPanel.remove(components - 2);
        revalidate();
        repaint();
    }

    /** Picks the first TrainColour not already chosen by an existing row. */
    private TrainColour defaultColourFor(int newRowIndex) {
        Set<TrainColour> taken = new HashSet<>();
        for (PlayerRow r : rows) taken.add(r.selectedColour());
        for (TrainColour c : TrainColour.values()) {
            if (!taken.contains(c)) return c;
        }
        // Should never happen at MAX_PLAYERS == TrainColour.values().length.
        return TrainColour.values()[newRowIndex % TrainColour.values().length];
    }

    /**
     * Enables or disables the add/remove buttons based on the current row count.
     */
    private void refreshControls() {
        addBtn.setEnabled(rows.size() < MAX_PLAYERS);
        removeBtn.setEnabled(rows.size() > MIN_PLAYERS);
    }

    // ---- start ----

    /**
     * Validates the player rows (non-empty names, unique colours) and the map
     * selection, then builds the game via {@link GameFactory} and shows the
     * {@link GameFrame}. Displays an inline error and aborts on invalid input.
     */
    private void onStart() {
        List<PlayerConfig> playerConfigs = new ArrayList<>();
        Set<TrainColour> seen = new HashSet<>();
        for (PlayerRow row : rows) {
            String name = row.name().trim();
            if (name.isEmpty()) {
                showError("Every player needs a name.");
                return;
            }
            TrainColour colour = row.selectedColour();
            if (!seen.add(colour)) {
                showError("Each player must pick a different colour.");
                return;
            }
            playerConfigs.add(new PlayerConfig(name, colour));
        }

        MapOption selected = (MapOption) mapCombo.getSelectedItem();
        if (selected == null) {
            showError("Pick a map version.");
            return;
        }
        GameFactory factory = new GameFactory(playerConfigs, selected.mapResource());
        GameFrame frame = factory.createApp();
        frame.setVisible(true);
        setVisible(false);
        dispose();
    }

    /**
     * Displays an inline validation message in the error label.
     *
     * @param msg the message to show
     */
    private void showError(String msg) {
        errorLabel.setText(msg);
    }

    // ---- inner classes ----

    /** One row of (label, name field, colour combo). */
    private static final class PlayerRow extends JPanel {
        private final JTextField nameField;
        private final JComboBox<TrainColour> colourCombo;

        /**
         * @param displayNumber 1-based player number shown on the row label
         * @param defaultColour  colour pre-selected in the colour combo
         */
        PlayerRow(int displayNumber, TrainColour defaultColour) {
            setLayout(new FlowLayout(FlowLayout.CENTER, 12, 4));
            setOpaque(false);

            JLabel label = new JLabel("Player " + displayNumber);
            label.setPreferredSize(new Dimension(80, 28));

            nameField = new JTextField("Player " + displayNumber, 16);
            nameField.setPreferredSize(new Dimension(240, 32));

            colourCombo = new JComboBox<>(TrainColour.values());
            colourCombo.setSelectedItem(defaultColour);
            colourCombo.setPreferredSize(new Dimension(160, 32));
            colourCombo.setRenderer(new TrainColourCellRenderer());

            add(label);
            add(nameField);
            add(colourCombo);
        }

        /** @return the entered player name (untrimmed) */
        String name() { return nameField.getText(); }

        /** @return the train colour currently selected for this row */
        TrainColour selectedColour() { return (TrainColour) colourCombo.getSelectedItem(); }
    }

    /** Renders a TrainColour as a coloured swatch + the enum name. */
    private static final class TrainColourCellRenderer extends DefaultListCellRenderer {
        /**
         * Renders a {@link TrainColour} value as its enum name preceded by a
         * small colour swatch.
         */
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value,
                                                      int index, boolean isSelected,
                                                      boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus);
            if (value instanceof TrainColour tc) {
                label.setText(tc.name());
                label.setIcon(swatchIcon(tc.getColor()));
                label.setIconTextGap(8);
            }
            return label;
        }

        /**
         * Builds a small square swatch icon filled with the given colour.
         *
         * @param color fill colour of the swatch
         * @return the swatch icon
         */
        private static ImageIcon swatchIcon(Color color) {
            int size = 14;
            BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
            java.awt.Graphics2D g = img.createGraphics();
            g.setColor(color);
            g.fillRect(0, 0, size, size);
            g.setColor(Color.DARK_GRAY);
            g.drawRect(0, 0, size - 1, size - 1);
            g.dispose();
            return new ImageIcon(img);
        }
    }

}
