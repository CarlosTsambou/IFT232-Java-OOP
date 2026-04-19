package labo6.session;

import labo6.Labo6Main;
import labo6.Ressources.Gender;
import labo6.User;
import labo6.behavior.CheckBehavior;
import labo6.behavior.CheckBehaviorSlowmo;
import labo6.behavior.WaitBehavior;
import labo6.behavior.WaitBehaviorNothing;
import labo6.bots.ChatBot;
//import labo6.bots.SlowmoChatBot;
import labo6.database.Picture;
import labo6.database.TextDatabase;
import labo6.database.TextList;
import labo6.database.TextMessage.TextKey;
import labo6.session.profiler.CasualProfile;
import labo6.session.profiler.Profiler;

public class CasualSession extends Session {
    public CasualSession(Labo6Main l, User u) {
        super(l, u);
    }
    @Override
    protected Profiler createProfiler() {
        return new CasualProfile(human);
    }
    @Override
    public TextList getSuitableMessages() {
        return TextDatabase.getAllMessages().remove(TextKey.isSeductive, true);
    }

    @Override
    protected ChatBot createChatBot(User peer, String name, Picture pic, Gender g) {
        return new ChatBot(
            this,      // Session actuelle (injectée)
            peer,      // User peer
            name,      // String name
            pic,       // Picture pic
            g,         // Gender g
            new CheckBehaviorSlowmo(),    // Comportement Slowmo pour vérification
            new WaitBehaviorNothing()     // Comportement d'attente (ne rien faire)
        );
    }
    
    @Override
    protected CheckBehavior createCheckBehavior() {
        return new CheckBehaviorSlowmo();
    }

    @Override
    protected WaitBehavior createWaitBehavior() {
        return new WaitBehaviorNothing();
    }
}