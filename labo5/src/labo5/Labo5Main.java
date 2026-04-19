package labo5;

import java.awt.EventQueue;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;

import labo5.celebrities.BroScienceCelebrity;
import labo5.celebrities.DramaticCelebrity;
import labo5.celebrities.PositiveCelebrity;
import labo5.celebrities.SocialMediaCelebrity;
import labo5.followers.Fanboy;
import labo5.followers.Hater;
import labo5.followers.MessageLog;
import labo5.followers.PressAgent;
import labo5.followers.Reposter;
import labo5.followers.SerialReposter;
import labo5.followers.Troll;
import labo5.ui.MessageView;

public class Labo5Main extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel background;
	private ArrayList<MessageView> views = new ArrayList<MessageView>();

	private ArrayList<SocialMediaCelebrity> celebs = new ArrayList<SocialMediaCelebrity>();
	private ArrayList<Reposter> fans = new ArrayList<Reposter>();
	private MessageLog log = new MessageLog();

	/*
	 * Initialisation des Celebrities et des Followers. �tablissement des liens
	 * entre eux.
	 */

	public Labo5Main(String[] args) {
        DramaticCelebrity dramaQueen = new DramaticCelebrity("BritneySpears", 2);
        PositiveCelebrity spiritualKing = new PositiveCelebrity("LookWithin", 3);
        BroScienceCelebrity superBro = new BroScienceCelebrity("JohnCena", 4);
        celebs.add(dramaQueen);
        celebs.add(spiritualKing);
        celebs.add(superBro);

        // Reposter normaux
        fans.add(new Reposter(this, "BritneyFan"));
        fans.add(new Reposter(this, "SpiritualFan"));
        fans.add(new Reposter(this, "JohnCenaFan"));

        // Établir les relations
        for (int i = 0; i < celebs.size(); i++) {
            celebs.get(i).attach(fans.get(i));
        }
        
        // MessageLog suit toutes les célébrités
        celebs.forEach(celeb -> celeb.attach(log));
        
        // SerialReposter
        SerialReposter nolife = new SerialReposter(this, "Nolife");
        celebs.forEach(celeb -> celeb.attach(nolife));
        
        // Hater et Fanboy
        Hater hater = new Hater("Hater", 1, dramaQueen);
        Fanboy fanboy = new Fanboy("Fanboy", 1, spiritualKing);
        
        // Reposter pour Hater et Fanboy
        Reposter haterFollower = new Reposter(this, "HaterFollower");
        Reposter fanboyFollower = new Reposter(this, "FanboyFollower");
        hater.attach(haterFollower);
        fanboy.attach(fanboyFollower);
        
        // MessageLog suit aussi Hater et Fanboy
        hater.attach(log);
        fanboy.attach(log);
        
        // Trolls
        Troll troll1 = new Troll(this, "Troll1", Util.TROLL_DICTIONNARY1, Util.TROLL_REPLY1);
        Troll troll2 = new Troll(this, "Troll2", Util.TROLL_DICTIONNARY2, Util.TROLL_REPLY2);
        celebs.forEach(celeb -> {
            celeb.attach(troll1);
            celeb.attach(troll2);
        });
        hater.attach(troll1);
        hater.attach(troll2);
        fanboy.attach(troll1);
        fanboy.attach(troll2);
        
        // PressAgent
        PressAgent agent = new PressAgent();
        celebs.forEach(celeb -> celeb.attachVeto(agent));
    }

    public void startTheDrama() {
        while (true) {
            for (SocialMediaCelebrity celeb : celebs) {
                celeb.changeStatus();
            }
        }
    }
	/*
	 * Initialisation de la fen�tre.
	 */
	private void initUI() {

		setTitle("FaceTwit");
		setSize(1600, 1000);
		background = new JPanel(new GridLayout(4, 5));
		for (MessageView view : views) {
			background.add(view);
		}

		add(background);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	public void addToMainWindow(MessageView view) {
		views.add(view);
	}

	public static void main(String[] args) {

		/*
		 * Mise en file de l'ex�cution de l'interface graphique pour le
		 * EventDispatchThread (gestionnaire de fen�tres).
		 */
		Labo5Main ex = new Labo5Main(args);

		EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {

				ex.initUI();
				ex.setVisible(true);
			}
		});

		ex.startTheDrama();
	}
}
