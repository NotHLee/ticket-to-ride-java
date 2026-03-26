import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

/**
 * Panel for a single player's name + color selection step.
 */
public class PlayerSetupPanel extends JPanel {

    private final JTextField nameField;
    private final JPanel colorPanel;
    private final JLabel statusLabel;
    private final JButton confirmBtn;
    private PlayerColor selectedColor = null;

    /**
     * @param playerNumber   1-based index, used for placeholder text
     * @param availableColors colors still available to pick
     * @param onConfirm      called with the confirmed Player when done
     */
    public PlayerSetupPanel(int playerNumber, List<PlayerColor> availableColors, Consumer<Player> onConfirm) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // Name input
        JLabel nameLabel = new JLabel("Enter your name:");
        nameLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        nameLabel.setAlignmentX(LEFT_ALIGNMENT);
        add(nameLabel);
        add(Box.createVerticalStrut(6));

        nameField = new JTextField();
        nameField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        nameField.setAlignmentX(LEFT_ALIGNMENT);
        add(nameField);
        add(Box.createVerticalStrut(16));

        // Color selection
        JLabel colorLabel = new JLabel("Choose your color:");
        colorLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        colorLabel.setAlignmentX(LEFT_ALIGNMENT);
        add(colorLabel);
        add(Box.createVerticalStrut(8));

        colorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        colorPanel.setAlignmentX(LEFT_ALIGNMENT);
        buildColorButtons(availableColors);
        add(colorPanel);
        add(Box.createVerticalStrut(12));

        // Status label
        statusLabel = new JLabel(" ", SwingConstants.CENTER);
        statusLabel.setFont(new Font("SansSerif", Font.ITALIC, 13));
        statusLabel.setForeground(Color.GRAY);
        statusLabel.setAlignmentX(LEFT_ALIGNMENT);
        add(statusLabel);
        add(Box.createVerticalStrut(12));

        // Confirm button
        confirmBtn = new JButton("Confirm");
        confirmBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        confirmBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        confirmBtn.setAlignmentX(LEFT_ALIGNMENT);
        confirmBtn.addActionListener(e -> {
            if (selectedColor == null) {
                JOptionPane.showMessageDialog(this, "Please select a color!", "Missing Color", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String name = nameField.getText().trim();
            if (name.isEmpty()) name = "Player " + playerNumber;
            onConfirm.accept(new Player(name, selectedColor));
        });
        add(confirmBtn);
    }

    private void buildColorButtons(List<PlayerColor> colors) {
        colorPanel.removeAll();
        selectedColor = null;

        for (PlayerColor c : colors) {
            JToggleButton btn = new JToggleButton(c.display());
            btn.setBackground(c.getAwt());
            btn.setForeground(c == PlayerColor.YELLOW ? Color.DARK_GRAY : Color.WHITE);
            btn.setFont(new Font("SansSerif", Font.BOLD, 13));
            btn.setFocusPainted(false);
            btn.setPreferredSize(new Dimension(80, 38));
            btn.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));

            btn.addActionListener(e -> {
                selectedColor = c;
                statusLabel.setText("Selected: " + c.display());
                statusLabel.setForeground(c.getAwt());
                for (Component comp : colorPanel.getComponents()) {
                    if (comp instanceof JToggleButton tb) {
                        tb.setSelected(tb == btn);
                        tb.setBorder(BorderFactory.createLineBorder(
                                tb.isSelected() ? Color.WHITE : Color.DARK_GRAY,
                                tb.isSelected() ? 3 : 1
                        ));
                    }
                }
            });

            colorPanel.add(btn);
        }

        colorPanel.revalidate();
        colorPanel.repaint();
    }
}