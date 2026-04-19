package labo7.commands;

import labo7.model.EditableDocument;

public class ToggleInsertCommand extends Command {
    private EditableDocument model;

    public ToggleInsertCommand(EditableDocument model) {
        this.model = model;
    }

    @Override
    public void execute() {
        if (model.isInsertMode()) {
            model.disableInsert();
        } else {
            model.enableInsert();
        }
    }
}