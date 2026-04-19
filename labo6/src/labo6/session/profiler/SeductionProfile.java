package labo6.session.profiler;

import labo6.database.*;
import labo6.Ressources.Gender;
import labo6.User;
import labo6.behavior.*;
import labo6.bots.ChatBot;

public class SeductionProfile extends Profiler {
    public SeductionProfile(User human) {
        super(human);
    }

    @Override
    public PictureList getSuitablePictures() {
        return PictureDatabase.getAllPictures()
               .keep(Picture.PictureKey.isSeductive, true);
    }

    @Override
    public TextList getSuitableMessages() {
        return TextDatabase.getAllMessages()
               .keep(TextMessage.TextKey.isSeductive, true);
    }

    @Override
    public CheckBehavior createCheckBehavior() {
        return new CheckBehaviorImpatient();
    }

    @Override
    public WaitBehavior createWaitBehavior() {
        return new WaitBehaviorSaySomething();
    }

    @Override
    public ChatBot createChatBot(User peer, String name, Picture pic, Gender g) {
        // Genre opposé à l'humain pour la séduction
        Gender oppositeGender = (human.getGender() == Gender.man) ? Gender.woman : Gender.man;
        return new ChatBot(null, peer, name, pic, oppositeGender, 
                         createCheckBehavior(), 
                         createWaitBehavior());
    }
}