package labo6.session;

import labo6.Labo6Main;
import labo6.Ressources.Gender;
import labo6.User;
import labo6.behavior.CheckBehavior;
import labo6.behavior.CheckBehaviorPatient;
import labo6.behavior.WaitBehavior;
import labo6.behavior.WaitBehaviorAsk;
import labo6.bots.*;
import labo6.database.*;
import labo6.session.profiler.NormalProfile;
import labo6.session.profiler.Profiler;

public class Session {
    protected User human;
    protected ChatBot robot;
    protected Labo6Main ui;
    protected boolean ended;
    protected Thread sleeper;
    protected Profiler profiler;

    public static final String NORMAL_SESSION = "normal";
    public static final String SEDUCTION_SESSION = "seduction";
    public static final String CASUAL_SESSION = "casual";
    

    protected Profiler createProfiler() {
        return new NormalProfile(human);
    }

    public Session(Labo6Main l, User u) {
        this.ui = l;
        this.human = u;
        this.ended = false;
        this.sleeper = Thread.currentThread();
    }

    public static Session createSession(String type, Labo6Main ui, User user) {
        switch(type) {
            case SEDUCTION_SESSION: return new SeductionSession(ui, user);
            case CASUAL_SESSION: return new CasualSession(ui, user);
            default: return new Session(ui, user);
        }
    }

    public void start() {
    	
    	profiler = createProfiler();
        robot = profiler.createChatBot(
            human,
            "Other",
            profiler.getSuitablePictures().random(),
            Gender.random()
        );
        
        robot = createChatBot(human, "Other", getSuitablePictures().random(), Gender.random());
        ui.initBackGround(robot);
        robot.appendMessage(generateGreeting());
        
        String oldText = human.getUI().getText();
        while (!hasEnded()) {
            robot.waitForUser();
            if (robot.checkForMakeUp(human.getUI().getText())) {
                robot.appendMessage(generateAnswer());
                oldText = human.getUI().getText();
            }
        }
    }

    public void changeChatBot() {
        robot = createChatBot(human, "Other", getSuitablePictures().random(), Gender.random());
        ui.initBackGround(robot);
        robot.appendMessage(generateGreeting());
    }

    protected ChatBot createChatBot(User peer, String name, Picture pic, Gender g) {
        return new ChatBot(this, peer, name, pic, g,  // 'this' passé comme Session
                         createCheckBehavior(),
                         createWaitBehavior());
    }
    
    protected CheckBehavior createCheckBehavior() {
        return new CheckBehaviorPatient();
    }

    protected WaitBehavior createWaitBehavior() {
        return new WaitBehaviorAsk();
    }

    protected String generateAnswer() {
        return getSuitableMessages().random().getMessage();
    }

    protected String generateGreeting() {
        return getSuitableMessages().keep(TextMessage.TextKey.isGreeting, true).random().getMessage();
    }

    protected PictureList getSuitablePictures() {
        return PictureDatabase.getAllPictures();
    }
    public TextList getSuitableMessages() {
        return TextDatabase.getAllMessages();
    }
    
   

    


    // ... (autres méthodes comme end() et hasEnded())
	/*
	 * protected String generateAnswer() { TextList allMessages =
	 * TextDatabase.getAllMessages(); TextMessage randomMessage =
	 * allMessages.random(); return randomMessage.getMessage(); }
	 */

	/*
	 * protected String generateGreeting() { TextList allMessages =
	 * TextDatabase.getAllMessages(); TextList greetings =
	 * allMessages.keep(TextKey.isGreeting, true); return
	 * greetings.random().getMessage(); }
	 */
	/*
	 * Appel� par le bouton SUIVANT
	 */
    
	public synchronized void end() {
		ended = true;
		sleeper.interrupt();
	}

	private synchronized boolean hasEnded() {
		return ended;
	}	
	
	

}
