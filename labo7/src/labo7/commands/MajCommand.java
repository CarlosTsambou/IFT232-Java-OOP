// MajCommand.java
package labo7.commands;

import labo7.model.EditableDocument;
import labo7.ui.EditorTextArea;

public class MajCommand extends EditDocumentCommand {
    public MajCommand(EditableDocument model, EditorTextArea textBox) {
        super(model, textBox);
    }

    @Override
    public void execute() {
    	saveState();
        model.capitalize(textBox.getSelectionStart(), textBox.getSelectionEnd());
    }
    
    @Override
    public void undo() {
        model.setText(previousState);
    }
}