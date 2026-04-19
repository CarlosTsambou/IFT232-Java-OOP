package labo6.session.profiler;

import labo6.Ressources.Gender;
import labo6.User;
import labo6.database.Picture;
import labo6.database.PictureList;
import labo6.database.TextList;
import labo6.database.TextMessage;
import labo6.behavior.CheckBehavior;
import labo6.behavior.CheckBehaviorPatient;
import labo6.behavior.WaitBehavior;
import labo6.behavior.WaitBehaviorAsk;
import labo6.behavior.*;
import labo6.bots.ChatBot;

public abstract class Profiler {
    protected User human;

    public Profiler(User human) {
        this.human = human;
    }

    // Méthodes abstraites
    public abstract PictureList getSuitablePictures();
    public abstract TextList getSuitableMessages();
    public abstract CheckBehavior createCheckBehavior();
    public abstract WaitBehavior createWaitBehavior();

    // Méthodes concrètes
    public ChatBot createChatBot(User peer, String name, Picture pic, Gender g) {
        return new ChatBot(null, peer, name, pic, g, 
                         createCheckBehavior(), 
                         createWaitBehavior());
    }

   
    protected String generateGreeting() {
        return getSuitableMessages().keep(TextMessage.TextKey.isGreeting, true).random().getMessage();
    }

    public String generateAnswer() {
        return getSuitableMessages().random().getMessage();
    }
}