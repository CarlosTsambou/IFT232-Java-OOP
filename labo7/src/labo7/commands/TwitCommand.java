// TwitCommand.java
package labo7.commands;

import labo7.model.EditableDocument;
import labo7.ui.EditorTextArea;

public class TwitCommand extends EditDocumentCommand {
    public TwitCommand(EditableDocument model, EditorTextArea textBox) {
        super(model, textBox);
    }

    @Override
    public void execute() {
    	saveState();
        if(model.getText().length() > 140) {
            model.setText(model.getText().substring(0, 140));
        }
    }
    
    @Override
    public void undo() {
        model.setText(previousState);
    }
}