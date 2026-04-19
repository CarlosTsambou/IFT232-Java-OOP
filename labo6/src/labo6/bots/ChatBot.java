package labo6.bots;

import labo6.Ressources.Gender;
import labo6.User;
import labo6.database.Picture;
import labo6.session.Session;
import labo6.behavior.CheckBehavior;
import labo6.behavior.WaitBehavior;

public class ChatBot extends User {
    private final User peer;
    private final Session session;
    private final CheckBehavior checkBehavior;
    private final WaitBehavior waitBehavior;

    public ChatBot(Session session, User peer, String name, Picture pic, Gender g,
                  CheckBehavior checkBehavior, WaitBehavior waitBehavior) {
        super(name, pic, g);
        this.session = session;
        this.peer = peer;
        this.checkBehavior = checkBehavior;
        this.waitBehavior = waitBehavior;
    }

    // Accesseurs nécessaires
    public User getPeer() {
        return peer;
    }

    public Session getSession() {
        return session;
    }

    // Comportements délégués
    public boolean checkForMakeUp(String text) {
        return checkBehavior.checkForMakeUp(this, text);
    }

    public void waitForUser() {
        waitBehavior.waitForUser(this);
    }

    // Méthodes utilitaires
    public void sleep(int time) {
        try { Thread.sleep(time); } 
        catch (InterruptedException e) {}
    }

    public void appendMessage(String msg) {
        getUI().appendMessage(msg);
    }
}