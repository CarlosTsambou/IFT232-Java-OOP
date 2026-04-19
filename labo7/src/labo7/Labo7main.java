package labo7;

import java.awt.EventQueue;
import labo7.commands.CommandLog;
import labo7.model.EditableDocument;
import labo7.ui.Editor;

public class Labo7main {
    public static void main(String[] args) {
        final EditableDocument doc = new EditableDocument();
        final CommandLog log = new CommandLog();
        
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                Editor editor = new Editor(doc);
                editor.initCommands(log);
                doc.setText("Texte initial");
                editor.setVisible(true);
            }
        });
    }
}