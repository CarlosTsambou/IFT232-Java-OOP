package labo6.behavior;

import labo6.bots.ChatBot;

public class CheckBehaviorImpatient extends CheckBehavior {
    @Override
    public boolean checkForMakeUp(ChatBot bot, String text) {
        return !text.trim().isEmpty();
    }
}