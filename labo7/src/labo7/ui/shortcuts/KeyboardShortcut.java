package labo7.ui.shortcuts;

import java.awt.KeyEventDispatcher;
import java.awt.event.KeyEvent;
import labo7.commands.Command;
import labo7.commands.Invoker;

public class KeyboardShortcut implements KeyEventDispatcher, Invoker {
    private final int keyCode;
    private final boolean needsControl;
    private Command command;

    public KeyboardShortcut(int keyCode, boolean needsControl) {
        this.keyCode = keyCode;
        this.needsControl = needsControl;
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent e) {
        if (e.getID() == KeyEvent.KEY_PRESSED && 
            e.getKeyCode() == keyCode && 
            e.isControlDown() == needsControl) {
            if (command != null) command.execute();
            return true;
        }
        return false;
    }

    @Override
    public void storeCommand(Command command) {
        this.command = command;
    }
}