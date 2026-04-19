package labo5.followers;

import labo5.Util;
import labo5.celebrities.SocialMediaCelebrity;

public class Fanboy extends SocialMediaCelebrity implements Follower {
    private SocialMediaCelebrity followedCelebrity;
    
    public Fanboy(String n, int wait, SocialMediaCelebrity celeb) {
        super(n, wait);
        this.followedCelebrity = celeb;
        celeb.attach(this);
    }
    @Override
    public void changeStatus() {
        // Statut initial
        setStatus(Util.getRandomString(Util.FANBOY_DICTIONNARY));
    }
    
    @Override
    public void update(String message, SocialMediaCelebrity source) {
        String response = Util.getRandomString(Util.FANBOY_DICTIONNARY);
        setStatus(Util.personnalize(followedCelebrity.getName(), response));
    }
}