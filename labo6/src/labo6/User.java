package labo6;

import labo6.Ressources.Country;
import labo6.Ressources.Gender;
import labo6.database.Picture;
import labo6.ui.UserPanel;

public class User {
    
    private UserPanel ui;
    private String name;
    private Country country = Country.Canada;
    private final Gender gender;  // Champ ajouté

    public User(String n, Picture profilePic, Gender gender) {
        this.name = n;
        this.gender = gender;  // Initialisation du genre
        ui = new UserPanel(name, profilePic.getPath(), Ressources.genderIcons[gender.value]);
    }
    
    public User(String n, Country c, Gender gender) {
        this.name = n;
        this.country = c;
        this.gender = gender;  // Initialisation du genre
        ui = new UserPanel(name, Ressources.flagImages[c.value], Ressources.genderIcons[gender.value]);
    }
    
    // Nouvelle méthode ajoutée
    public Gender getGender() {
        return gender;
    }
    
    // Méthodes existantes inchangées
    public UserPanel getUI() {
        return ui;
    }
    
    public String getText() {
        return getUI().getText();
    }
    
    public String getLastLine() {
        String text = getUI().getText();
        String[] lines = text.split("\n");
        
        String line = lines[lines.length-1];
        if(line.length() == 0 && lines.length > 1) {
            line = lines[lines.length-2];
        }
                
        return line;
    }
    
    public Country getCountry() {
        return country;
    }
}