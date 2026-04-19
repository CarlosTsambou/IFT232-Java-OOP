package labo6.behavior;

import labo6.bots.ChatBot;

public class CheckBehaviorPatient extends CheckBehavior {
    @Override
    public boolean checkForMakeUp(ChatBot bot, String text) {
        return bot.getPeer().getLastLine().endsWith("?");
    }
}