package labo6.session;

import labo6.Labo6Main;
import labo6.Ressources.Gender;
import labo6.User;
import labo6.behavior.CheckBehavior;
import labo6.behavior.CheckBehaviorImpatient;
import labo6.behavior.WaitBehavior;
import labo6.behavior.WaitBehaviorSaySomething;
import labo6.bots.ChatBot;
//import labo6.bots.ImpatientChatBot;
import labo6.database.Picture;
import labo6.database.TextDatabase;
import labo6.database.TextList;
import labo6.database.TextMessage.TextKey;
import labo6.session.profiler.Profiler;
import labo6.session.profiler.SeductionProfile;

public class SeductionSession extends Session {
    public SeductionSession(Labo6Main l, User u) {
        super(l, u);
    }
    
    @Override
    protected Profiler createProfiler() {
        return new SeductionProfile(human);
    }

    @Override
    public TextList getSuitableMessages() {
        return TextDatabase.getAllMessages().keep(TextKey.isSeductive, true);
    }

    @Override
    protected ChatBot createChatBot(User peer, String name, Picture pic, Gender g) {
        return new ChatBot(
            this,          // Session actuelle
            peer,          // User peer
            name,          // String name
            pic,           // Picture pic
            g,             // Gender g
            new CheckBehaviorImpatient(),  // Comportement impatient
            new WaitBehaviorSaySomething() // Comportement qui relance la conversation
        );
    }
    
    @Override
    protected CheckBehavior createCheckBehavior() {
        return new CheckBehaviorImpatient();
    }

    @Override
    protected WaitBehavior createWaitBehavior() {
        return new WaitBehaviorSaySomething();
    }
}