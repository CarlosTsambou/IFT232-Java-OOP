package labo6.behavior;

import labo6.bots.ChatBot;
import labo6.database.TextMessage.TextKey;

public class WaitBehaviorAsk extends WaitBehavior {
    @Override
    public void waitForUser(ChatBot bot) {
        bot.sleep(2000);
        String question = getSuitableMessages(bot)
                         .keep(TextKey.isQuestion, true)
                         .random()
                         .getMessage();
        bot.appendMessage(question);
    }
}