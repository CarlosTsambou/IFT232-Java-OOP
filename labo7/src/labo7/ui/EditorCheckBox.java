package labo7.ui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBox;
import labo7.commands.Command;
import labo7.commands.Invoker;

public class EditorCheckBox extends JCheckBox implements ActionListener, Invoker {
    private static final long serialVersionUID = 1L;
    private Command command;

    public EditorCheckBox(String label) {
        super(label);
        addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        if (command != null) {
            command.execute();
        }
    }

    @Override
    public void storeCommand(Command command) {
        this.command = command;
    }
}