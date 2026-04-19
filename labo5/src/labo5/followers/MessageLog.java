package labo5.followers;

import labo5.celebrities.SocialMediaCelebrity;

public class MessageLog implements Follower {
    @Override
    public void update(String message, SocialMediaCelebrity source) {
        System.out.println(message);
    }
}