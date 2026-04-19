package labo5.followers;

import labo5.Labo5Main;
import labo5.celebrities.SocialMediaCelebrity;
import labo5.ui.MessageView;

public class Reposter implements Follower {
    protected MessageView viewport;
    private String name;
    
    public Reposter(Labo5Main ui, String n) {
        name = n;
        viewport = new MessageView(ui, name + " news feed");        
    }
        
    @Override
    public void update(String message, SocialMediaCelebrity source) {
        viewport.appendMessage(message);
    }
}