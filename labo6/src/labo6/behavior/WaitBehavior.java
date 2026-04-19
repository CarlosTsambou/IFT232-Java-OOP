package labo6.behavior;

import labo6.bots.ChatBot;
import labo6.database.TextList;
import labo6.database.TextMessage.TextKey;

public abstract class WaitBehavior {
    public abstract void waitForUser(ChatBot bot);
    
    protected TextList getSuitableMessages(ChatBot bot) {
        return bot.getSession().getSuitableMessages();
    }
}