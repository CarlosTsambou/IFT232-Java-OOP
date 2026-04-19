package labo7.commands;

import labo7.model.EditableDocument;
import labo7.ui.EditorTextArea;
import java.util.HashMap;
import java.util.Map;

public class CommandFactory {
    private static final Map<String, Command> instances = new HashMap<>();

    // Méthodes pour créer/get les instances uniques
    public static CopyCommand createCopyCommand(EditableDocument model, EditorTextArea textBox) {
        String key = "CopyCommand_" + model.hashCode() + "_" + textBox.hashCode();
        return (CopyCommand)instances.computeIfAbsent(key, 
            k -> new CopyCommand(model, textBox));
    }

    public static CutCommand createCutCommand(EditableDocument model, EditorTextArea textBox) {
        String key = "CutCommand_" + model.hashCode() + "_" + textBox.hashCode();
        return (CutCommand)instances.computeIfAbsent(key, 
            k -> new CutCommand(model, textBox));
    }

    public static PasteCommand createPasteCommand(EditableDocument model, EditorTextArea textBox) {
        String key = "PasteCommand_" + model.hashCode() + "_" + textBox.hashCode();
        return (PasteCommand)instances.computeIfAbsent(key, 
            k -> new PasteCommand(model, textBox));
    }

    public static MajCommand createMajCommand(EditableDocument model, EditorTextArea textBox) {
        String key = "MajCommand_" + model.hashCode() + "_" + textBox.hashCode();
        return (MajCommand)instances.computeIfAbsent(key, 
            k -> new MajCommand(model, textBox));
    }

    public static MinCommand createMinCommand(EditableDocument model, EditorTextArea textBox) {
        String key = "MinCommand_" + model.hashCode() + "_" + textBox.hashCode();
        return (MinCommand)instances.computeIfAbsent(key, 
            k -> new MinCommand(model, textBox));
    }

    public static TwitCommand createTwitCommand(EditableDocument model, EditorTextArea textBox) {
        String key = "TwitCommand_" + model.hashCode() + "_" + textBox.hashCode();
        return (TwitCommand)instances.computeIfAbsent(key, 
            k -> new TwitCommand(model, textBox));
    }

    // Commandes sans dépendances
    public static UndoCommand createUndoCommand(CommandLog log) {
        String key = "UndoCommand_" + log.hashCode();
        return (UndoCommand)instances.computeIfAbsent(key, 
            k -> new UndoCommand(log));
    }

    public static RedoCommand createRedoCommand(CommandLog log) {
        String key = "RedoCommand_" + log.hashCode();
        return (RedoCommand)instances.computeIfAbsent(key, 
            k -> new RedoCommand(log));
    }

    public static ToggleInsertCommand createToggleInsertCommand(EditableDocument model) {
        String key = "ToggleInsertCommand_" + model.hashCode();
        return (ToggleInsertCommand)instances.computeIfAbsent(key, 
            k -> new ToggleInsertCommand(model));
    }
}