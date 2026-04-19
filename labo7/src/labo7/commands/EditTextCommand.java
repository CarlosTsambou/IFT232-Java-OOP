package labo7.commands;

import labo7.model.EditableDocument;
import labo7.ui.EditorTextArea;

public class EditTextCommand extends EditDocumentCommand {
    private String newText;

    public EditTextCommand(EditableDocument model, EditorTextArea textBox, String newText) {
        super(model, textBox);
        this.newText = newText;
    }

    @Override
    public void execute() {
        saveState();
        model.setText(newText);
    }

    @Override
    public void undo() {
        model.setText(previousState);
    }

    @Override
    public EditTextCommand clone() {
        return (EditTextCommand) super.clone();
    }
}