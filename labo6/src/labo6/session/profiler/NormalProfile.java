package labo6.session.profiler;

import labo6.Ressources.Country;
import labo6.User;
import labo6.behavior.CheckBehavior;
import labo6.behavior.CheckBehaviorPatient;
import labo6.behavior.WaitBehavior;
import labo6.behavior.WaitBehaviorAsk;
import labo6.database.*;
import labo6.database.Picture.PictureKey;
import labo6.database.TextMessage.Language;

public class NormalProfile extends Profiler {
    public NormalProfile(User human) {
        super(human);
    }


    @Override
    public CheckBehavior createCheckBehavior() {
        return new CheckBehaviorPatient();
    }

    @Override
    public WaitBehavior createWaitBehavior() {
        return new WaitBehaviorAsk();
    }
    
    @Override
    public TextList getSuitableMessages() {
        TextList messages = TextDatabase.getAllMessages();
        switch(human.getCountry()) {
            case France:
            case Quebec:
                return messages.keep(TextMessage.TextKey.language, Language.french);
            default:
                return messages.keep(TextMessage.TextKey.language, Language.english);
        }
    }

    @Override
    public PictureList getSuitablePictures() {
        PictureList pics = PictureDatabase.getAllPictures();
        if (human.getCountry() == Country.Japan) {
            return pics.keep(PictureKey.isComic, true);
        }
        return pics;
    }
}