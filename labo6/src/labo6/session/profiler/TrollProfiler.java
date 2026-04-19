package labo6.session.profiler;

import labo6.Ressources.Gender;
import labo6.User;
import labo6.behavior.CheckBehavior;
import labo6.behavior.CheckBehaviorImpatient;
import labo6.behavior.WaitBehavior;
import labo6.behavior.WaitBehaviorSaySomething;
import labo6.bots.ChatBot;
import labo6.database.*;

public class TrollProfiler extends Profiler {
    private int consecutiveMessages = 0;

    public TrollProfiler(User human) {
        super(human);
    }

    @Override
    public PictureList getSuitablePictures() {
        return PictureDatabase.getAllPictures();
    }

    @Override
    public TextList getSuitableMessages() {
        TextList messages = TextDatabase.getAllMessages();
        if (consecutiveMessages > 1) {
            return messages.keep(TextMessage.TextKey.isPassiveAggressive, true);
        }
        return messages.keep(TextMessage.TextKey.isOffensive, true);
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
        return new ChatBot(null, peer, name, pic, Gender.random(), // Genre aléatoire
                         createCheckBehavior(),
                         createWaitBehavior());
    }
}