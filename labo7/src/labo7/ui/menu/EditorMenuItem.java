package labo7.ui.menu;

import javax.swing.JMenuItem;
import labo7.commands.Command;

public class EditorMenuItem extends JMenuItem {
    public EditorMenuItem(String label, Command command) {
        super(label);
        addActionListener(e -> command.execute());
    }
}