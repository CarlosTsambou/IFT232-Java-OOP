package labo6.behavior;

import labo6.bots.ChatBot;

public class WaitBehaviorSaySomething extends WaitBehavior {
    @Override
    public void waitForUser(ChatBot bot) {
        bot.sleep(1000);
        bot.appendMessage("Hey, are you still there?");
    }
}