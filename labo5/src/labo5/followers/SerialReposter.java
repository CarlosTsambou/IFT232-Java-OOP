package labo5.followers;

import labo5.Labo5Main;
import labo5.Util;
import labo5.celebrities.SocialMediaCelebrity;
import labo5.ui.MessageView;

public class SerialReposter implements Follower {
    private MessageView viewport;
    private String name;
    
    public SerialReposter(Labo5Main ui, String n) {
        name = n;
        viewport = new MessageView(ui, name + " serial feed");
    }
    
    @Override
    public void update(String message, SocialMediaCelebrity source) {
        String personalized = Util.personnalize(source.getName(), message);
        viewport.appendMessage(personalized);
    }
}