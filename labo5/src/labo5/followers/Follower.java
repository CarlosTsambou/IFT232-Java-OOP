package labo5.followers;

import labo5.celebrities.SocialMediaCelebrity;

public interface Follower {
    void update(String message, SocialMediaCelebrity source);
}