package labo5.followers;

import labo5.Labo5Main;
import labo5.Util;
import labo5.celebrities.SocialMediaCelebrity;
import labo5.ui.MessageView;

public class Troll implements Follower {
    private MessageView viewport;
    private String[] dictionary;
    private String reply;
    
    public Troll(Labo5Main ui, String name, String[] dict, String reply) {
        this.viewport = new MessageView(ui, name);
        this.dictionary = dict;
        this.reply = reply;
    }
    
    @Override
    public void update(String message, SocialMediaCelebrity source) {
        if (Util.contains(message, dictionary)) {
            String replyWithSource = source.getName() + " got trolled: " + reply;
            viewport.appendMessage(replyWithSource);
        }
    }
}