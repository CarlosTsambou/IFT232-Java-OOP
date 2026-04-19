package labo6.behavior;

import labo6.bots.ChatBot;

public class CheckBehaviorSlowmo extends CheckBehavior {
    private String previousLine = "";
    
    @Override
    public boolean checkForMakeUp(ChatBot bot, String text) {
        String currentLine = bot.getPeer().getLastLine();
        boolean result = currentLine.equals(previousLine);
        previousLine = currentLine;
        return result;
    }
}