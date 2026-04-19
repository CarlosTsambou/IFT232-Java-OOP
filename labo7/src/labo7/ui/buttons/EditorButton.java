package labo7.ui.buttons;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import labo7.commands.Command;
import labo7.commands.Invoker;

public class EditorButton extends JButton implements ActionListener, Invoker {
    private static final long serialVersionUID = 1L;
    private Command command;

    public EditorButton(String label) {
        super(label);
        setMaximumSize(new Dimension(120, 20));
        this.addActionListener(this);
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