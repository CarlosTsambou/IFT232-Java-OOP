package labo7.ui.shortcuts;

import java.awt.KeyEventDispatcher;
import java.awt.KeyboardFocusManager;
import java.util.ArrayList;
import java.util.List;

public class ShortcutManager {
    private final List<KeyEventDispatcher> shortcuts;

    public ShortcutManager() {
        shortcuts = new ArrayList<>();
        KeyboardFocusManager.getCurrentKeyboardFocusManager()
            .addKeyEventDispatcher(e -> {
                for (KeyEventDispatcher sc : shortcuts) {
                    if (sc.dispatchKeyEvent(e)) return true;
                }
                return false;
            });
    }

    public void addShortcut(KeyboardShortcut shortcut) {
        shortcuts.add(shortcut);
    }
}