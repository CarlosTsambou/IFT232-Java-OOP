package labo7.commands;

import java.util.Stack;

public class CommandLog {
    private final Stack<EditDocumentCommand> undoStack = new Stack<>();
    private final Stack<EditDocumentCommand> redoStack = new Stack<>();

    public void add(EditDocumentCommand cmd) {
        undoStack.push(cmd);
        redoStack.clear();
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            EditDocumentCommand cmd = undoStack.pop();
            cmd.undo();
            redoStack.push(cmd);
        }
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            EditDocumentCommand cmd = redoStack.pop();
            cmd.execute();
            undoStack.push(cmd);
        }
    }

    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    public boolean canRedo() {
        return !redoStack.isEmpty();
    }
}