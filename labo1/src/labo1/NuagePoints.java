package labo1;

import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Scanner;

public class NuagePoints extends Dessin{

    protected ArrayList<Point> tab;
    protected int nombrepoint;

    public NuagePoints() {
        tab = new ArrayList<Point> ();
        nombrepoint=0;
    }



    public void dessiner(Graphics2D graph){
        for(int i=0; i<nombrepoint; i++) {	graph.drawLine(tab.get(i).getX() , tab.get(i).getY() , tab.get(i).getX() , tab.get(i).getY() );

            tab.get(i).dessiner(graph );}

    }

    public String toString() {
        StringBuilder result = new StringBuilder();
        for(Point point : tab) {
            result.append(point.toString()).append("/n");
        }
        return result.toString();
    }


    public void lire(Scanner reader) {
        nombrepoint = reader.nextInt();
        for(int i=0; i<nombrepoint; i++) {
            Point p1 = new Point();
            p1.lire(reader);
            tab.add(p1);
        }


    }
    public ArrayList<Point> getTab() {
        return tab;
    }
}
