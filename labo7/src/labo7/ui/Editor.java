package labo7.ui;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.KeyboardFocusManager;
import java.awt.event.KeyEvent;
import java.lang.reflect.Field;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import labo7.commands.*;
import labo7.model.EditableDocument;
import labo7.ui.buttons.EditorButton;
import labo7.ui.shortcuts.KeyboardShortcut;
import labo7.ui.shortcuts.ShortcutManager;

@SuppressWarnings("serial")
public class Editor extends JFrame {
    private EditableDocument model;
    private EditorTextArea textBox;
    private EditorButton copyButton, cutButton, pasteButton, majButton, minButton, twitButton, undo, redo;
    private EditorCheckBox insert;
    private ShortcutManager shortcuts;
    private CommandLog commandLog;

    public Editor(EditableDocument doc) {
    	
        setModel(doc);
        setSize(800,600);
        setTitle("TwitEdit");

        Font font = new Font("Arial", Font.BOLD, 20);
        JPanel background = new JPanel();
        background.setLayout(new BoxLayout(background, BoxLayout.X_AXIS));

        // Initialisation des composants
        textBox = new EditorTextArea(500, 400, model);
        textBox.setFont(font);
        textBox.setLineWrap(true);
        textBox.setWrapStyleWord(true);

        // Panneau des boutons
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));
        buttonsPanel.setMaximumSize(new Dimension(130,600));

        copyButton = new EditorButton("Copier");
        cutButton = new EditorButton("Couper");
        pasteButton = new EditorButton("Coller");
        majButton = new EditorButton("MAJUSCULES");
        minButton = new EditorButton("minuscules");
        twitButton = new EditorButton("Twitterize");
        undo = new EditorButton("undo");
        redo = new EditorButton("redo");
        
     // Initialisation du ShortcutManager
        shortcuts = new ShortcutManager();

        buttonsPanel.add(Box.createVerticalGlue());
        buttonsPanel.add(copyButton);
        buttonsPanel.add(cutButton);
        buttonsPanel.add(pasteButton);
        buttonsPanel.add(majButton);
        buttonsPanel.add(minButton);
        buttonsPanel.add(twitButton);
        buttonsPanel.add(Box.createVerticalGlue());

        background.add(buttonsPanel);
        background.add(Box.createHorizontalGlue());

        // Panneau principal
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.add(textBox);

        // Panneau de contrôle
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.X_AXIS));
        insert = new EditorCheckBox("Insertion"); // Constructeur simplifié
        insert.setSelected(true);
        controlPanel.add(undo);
        controlPanel.add(redo);
        controlPanel.add(insert);
        textPanel.add(controlPanel);

        background.add(textPanel);
        add(background);

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void initCommands(CommandLog log) {
        this.commandLog = log;
        
        if (textBox != null) {
            try {
                Field logField = EditorTextArea.class.getDeclaredField("commandLog");
                logField.setAccessible(true);
                logField.set(textBox, log);
            } catch (Exception e) {
                System.err.println("Could not set commandLog: " + e.getMessage());
            }
        }
        
        // Utilisation de la Factory corrigée
        bindReversibleCommand(pasteButton, CommandFactory.createPasteCommand(model, textBox));
        bindReversibleCommand(copyButton, CommandFactory.createCopyCommand(model, textBox));
        bindReversibleCommand(cutButton, CommandFactory.createCutCommand(model, textBox));
        bindReversibleCommand(majButton, CommandFactory.createMajCommand(model, textBox));
        bindReversibleCommand(minButton, CommandFactory.createMinCommand(model, textBox));
        bindReversibleCommand(twitButton, CommandFactory.createTwitCommand(model, textBox));
        
        undo.storeCommand(CommandFactory.createUndoCommand(log));
        redo.storeCommand(CommandFactory.createRedoCommand(log));
        
        insert.storeCommand(CommandFactory.createToggleInsertCommand(model));
        
        addKeyboardShortcut(KeyEvent.VK_Z, true, CommandFactory.createUndoCommand(log));
        addKeyboardShortcut(KeyEvent.VK_Y, true, CommandFactory.createRedoCommand(log));
    }

    // Méthode helper ajoutée
    private void bindReversibleCommand(EditorButton btn, EditDocumentCommand cmd) {
        btn.storeCommand(new Command() {
            @Override public void execute() {
                EditDocumentCommand instance = cmd.clone();
                instance.execute();
                commandLog.add(instance);
            }
        });
    }

    // Méthode helper pour raccourcis
    private void addKeyboardShortcut(int key, boolean needsCtrl, Command cmd) {
        KeyboardShortcut shortcut = new KeyboardShortcut(key, needsCtrl);
        shortcut.storeCommand(cmd);
        shortcuts.addShortcut(shortcut);
    }
    public void setModel(EditableDocument doc) {
        model = doc;
    }
}