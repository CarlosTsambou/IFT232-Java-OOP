package labo7.commands;

import labo7.model.EditableDocument;
import labo7.ui.EditorTextArea;


public class CopyCommand extends EditDocumentCommand {
    public CopyCommand(EditableDocument model, EditorTextArea textBox) {
        super(model, textBox);
    }

    @Override
    public void execute() {
    	saveState();
        model.copy(textBox.getSelectionStart(), textBox.getSelectionEnd());
    }
    
    @Override
    public void undo() {
        model.setText(previousState);
    }
}