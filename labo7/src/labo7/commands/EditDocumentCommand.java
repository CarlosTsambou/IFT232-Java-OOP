package labo7.commands;

import labo7.model.EditableDocument;
import labo7.ui.EditorTextArea;

public abstract class EditDocumentCommand extends Command implements Cloneable {
    protected EditableDocument model;
    protected EditorTextArea textBox;
    protected String previousState;

    public EditDocumentCommand(EditableDocument model, EditorTextArea textBox) {
        this.model = model;
        this.textBox = textBox;
    }

    public void saveState() {
        this.previousState = model.getText();
    }

    public abstract void undo();

    @Override
    public EditDocumentCommand clone() {
        try {
            return (EditDocumentCommand) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone non supporté", e);
        }
    }
}