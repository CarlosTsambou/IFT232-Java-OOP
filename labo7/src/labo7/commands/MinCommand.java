// MinCommand.java
package labo7.commands;

import labo7.model.EditableDocument;
import labo7.ui.EditorTextArea;

public class MinCommand extends EditDocumentCommand {
    public MinCommand(EditableDocument model, EditorTextArea textBox) {
        super(model, textBox);
    }

    @Override
    public void execute() {
    	saveState();
        model.minimize(textBox.getSelectionStart(), textBox.getSelectionEnd());
    }
    
    @Override
    public void undo() {
        model.setText(previousState);
    }
}