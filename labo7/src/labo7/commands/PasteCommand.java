package labo7.commands;

import labo7.model.EditableDocument;
import labo7.ui.EditorTextArea;

public class PasteCommand extends EditDocumentCommand {
    public PasteCommand(EditableDocument model, EditorTextArea textBox) {
        super(model, textBox);
    }

    @Override
    public void execute() {
        saveState();
        model.paste(textBox.getSelectionStart());
    }

    @Override
    public void undo() {
        model.setText(previousState);
    }
}