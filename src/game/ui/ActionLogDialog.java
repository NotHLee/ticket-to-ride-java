package ui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import javax.swing.DefaultListModel;
import javax.swing.JDialog;
import javax.swing.JList;
import javax.swing.JScrollPane;
import log.ActionLog;
import log.ActionLogEntry;

/**
 * Modal-less dialog that displays the {@link ActionLog} entries as a scrollable
 * list. Rebuilt from a fresh snapshot each time it's opened so the player sees
 * the latest history without needing to keep it open mid-game.
 */
public class ActionLogDialog {

    private ActionLogDialog() {}

    /**
     * Opens a scrollable dialog listing the current action log entries, built
     * from a fresh snapshot and positioned relative to the given parent.
     *
     * @param parent component the dialog is positioned relative to
     * @param log    the action log to display
     */
    public static void show(Component parent, ActionLog log) {
        DefaultListModel<String> model = new DefaultListModel<>();
        for (ActionLogEntry entry : log.snapshot()) {
            model.addElement(entry.toString());
        }
        if (model.isEmpty()) {
            model.addElement("(no actions yet)");
        }

        JList<String> list = new JList<>(model);
        list.setFont(UITheme.BODY_FONT);
        list.setBackground(UITheme.PANEL_BG);
        list.setForeground(UITheme.TEXT);

        JScrollPane scroll = new JScrollPane(list);
        scroll.setPreferredSize(new Dimension(420, 320));

        JDialog dialog = new JDialog();
        dialog.setTitle("Action Log");
        dialog.setLayout(new BorderLayout());
        dialog.add(scroll, BorderLayout.CENTER);
        dialog.pack();
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }
}
