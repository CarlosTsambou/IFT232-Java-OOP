package labo7.ui.menu;

import javax.swing.JPopupMenu;
import labo7.commands.*;
import labo7.model.EditableDocument;
import labo7.ui.EditorTextArea;

public class EditorMenu extends JPopupMenu {
    public EditorMenu(EditableDocument model, EditorTextArea textBox, CommandLog log) {
        boolean hasSelection = textBox.getSelectionStart() != textBox.getSelectionEnd();
        
        if (hasSelection) {
            add(new EditorMenuItem("Copier", CommandFactory.createCopyCommand(model, textBox)));
            add(new EditorMenuItem("Couper", CommandFactory.createCutCommand(model, textBox)));
            add(new EditorMenuItem("MAJUSCULES", CommandFactory.createMajCommand(model, textBox)));
            add(new EditorMenuItem("minuscules", CommandFactory.createMinCommand(model, textBox)));
        }
        
        if (!hasSelection) {
            add(new EditorMenuItem("Coller", CommandFactory.createPasteCommand(model, textBox)));
        }
        
        if (log.canUndo()) {
            add(new EditorMenuItem("Undo", CommandFactory.createUndoCommand(log)));
        }
        
        if (log.canRedo()) {
            add(new EditorMenuItem("Redo", CommandFactory.createRedoCommand(log)));
        }
    }
}