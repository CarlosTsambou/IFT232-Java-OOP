package labo1;

import java.awt.EventQueue;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.util.Scanner;

import javax.swing.JFrame;

public class Labo1Main extends JFrame {

 
	private static final long serialVersionUID = 1L;	
	
	/*
	 * Cette fonction initialise le dessin. Elle lit un Point
	 * au clavier ou à partir du fichier. 
	 * MODIFICATIONS À FAIRE ICI
	 */	
	private DessinCompose initDessin(Scanner reader){
		
		//Le type de cette variable devra changer (no 3 et suivants)
		DessinCompose p = new DessinCompose();
		
			p.lire(reader);		
		
		return p;			
	}
	
	/*
	 * Initialisation de la fenêtre.
	 * MODIFICATIONS À FAIRE ICI
	 */
    private void initUI(Scanner reader) {
    	
    	//Obtention d'un point à partir du fichier ou du clavier
    	//Le type de cette variable devra changer (no 3 et suivants)
    	DessinCompose laligne = initDessin(reader);

    	//Affichage sur la console de la valeur du point
    	System.out.println(laligne);
    	
    	//Panneau qui sert de surface pour dessiner.
        PanneauDessin surface = new PanneauDessin(laligne);
        
        //La surface de dessin est placée dans la fenêtre.
        add(surface);
        
        //Configurations relatives à la fenêtre.
        setTitle("Labo 1");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
	
		
	/* AUCUNE MODIFICATION À FAIRE DANS LE RESTE DE CETTE CLASSE.
	 * Initialisation de la classe de test.
	 * On obtient un nom de fichier des paramètres d'exécution.
	 * Si on n'a pas de paramètre ou un fichier inexistant, on utilise
	 * le clavier comme flot d'entrée.
	 */
	
	public Labo1Main(String[] args) {	
		
		Scanner reader = new Scanner(System.in);
		
    	if(args.length ==1){
			
			String file = args[0];		
		
		try {
				System.out.println("Lecture du fichier " + file + "...");
				reader = new Scanner(new FileReader(file));				
		}

		catch (FileNotFoundException e) {
			System.out.println("Fichier non trouvé...\nEntrez des coordonnées manuellement:");
			reader = new Scanner(new InputStreamReader(System.in));
		}
    	}
		else
		{
			System.out.println("Aucun fichier en paramètre. Entrez les données dans la console.");
			reader = new Scanner(System.in);
		}

        initUI(reader);
    }


    public static void main(String[] args) {
    	
    	
    	/*
    	 * Mise en file de l'exécution de l'interface graphique pour le 
    	 * EventDispatchThread (gestionnaire de fenêtres).
    	 */
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {

                Labo1Main ex = new Labo1Main(args);
                ex.setVisible(true);
            }
        });
    }
}
