package labo5.celebrities;

import labo5.followers.Follower;
import labo5.followers.VetoFollower;

import java.util.ArrayList;
import java.util.List;

public abstract class Sujet {
    private List<Follower> followers = new ArrayList<>();
    private List<VetoFollower> vetoFollowers = new ArrayList<>();
    
    public void attach(Follower follower) {
        followers.add(follower);
    }
    
    public void attachVeto(VetoFollower follower) {
        vetoFollowers.add(follower);
    }
    
    protected boolean checkVeto(String proposedStatus) {
        for (VetoFollower follower : vetoFollowers) {
            if (follower.checkVeto(proposedStatus)) {
                return true;
            }
        }
        return false;
    }
    
    protected void notifyFollowers(String message) {
        for (Follower follower : followers) {
            follower.update(message, (SocialMediaCelebrity) this); // 'this' est la SocialMediaCelebrity
        }
    }
}