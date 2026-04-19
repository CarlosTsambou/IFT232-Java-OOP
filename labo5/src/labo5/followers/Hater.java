package labo5.followers;

import labo5.Util;
import labo5.celebrities.SocialMediaCelebrity;

public class Hater extends SocialMediaCelebrity implements Follower {
    private SocialMediaCelebrity followedCelebrity;
    
    public Hater(String n, int wait, SocialMediaCelebrity celeb) {
        super(n, wait);
        this.followedCelebrity = celeb;
        celeb.attach(this);
    }
    
    @Override
    public void changeStatus() {
        setStatus(Util.getRandomString(Util.HATER_DICTIONNARY));
    }
    
    @Override
    public void update(String message, SocialMediaCelebrity source) {
        // source n'est pas utilisé ici car on suit déjà followedCelebrity
        String response = Util.getRandomString(Util.HATER_DICTIONNARY);
        setStatus(Util.personnalize(followedCelebrity.getName(), response));
    }
}