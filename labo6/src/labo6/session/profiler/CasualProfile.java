package labo6.session.profiler;

import labo6.database.*;
import labo6.User;
import labo6.behavior.*;

public class CasualProfile extends Profiler {
    public CasualProfile(User human) {
        super(human);
    }

    @Override
    public PictureList getSuitablePictures() {
        return PictureDatabase.getAllPictures()
               .remove(Picture.PictureKey.isSeductive, true);
    }

    @Override
    public TextList getSuitableMessages() {
        return TextDatabase.getAllMessages()
               .remove(TextMessage.TextKey.isSeductive, true);
    }

    @Override
    public CheckBehavior createCheckBehavior() {
        return new CheckBehaviorSlowmo();
    }

    @Override
    public WaitBehavior createWaitBehavior() {
        return new WaitBehaviorNothing();
    }
}