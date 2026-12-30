
/** @author (Anfel)*/


public class FeuSignalisation {
    public static final int DUREE_VERT = 30;
    public static final int DUREE_ORANGE = 5;
    public static final int DUREE_ROUGE = 35;
    
    private final CouleurFeu couleurInitiale;
    private CouleurFeu couleur;   // CouleurFeu : dans CouleurFeu.java
    private int tempsEcoule;         // temps passé dans la couleur actuelle

    // Appelé par : IntersectionFeux (création des deux feux)
    public FeuSignalisation(CouleurFeu couleurInitiale) {
        if (couleurInitiale == null) {
            throw new IllegalArgumentException("La couleur initiale du feu ne peut pas être nulle.");
        }
        this.couleurInitiale = couleurInitiale;
        this.couleur = couleurInitiale;
        this.tempsEcoule = 0;
    }

    // Appelée par : IntersectionFeux.mettreAJourFeux()
    public void mettreAJourCouleur() {
       tempsEcoule++;
        switch (couleur) {
            case VERT:
                if (tempsEcoule >= DUREE_VERT) {
                    couleur = CouleurFeu.ORANGE;
                    tempsEcoule = 0;
                }
                break;
            case ORANGE:
                if (tempsEcoule >= DUREE_ORANGE) {
                    couleur = CouleurFeu.ROUGE;
                    tempsEcoule = 0;
                }
                break;
            case ROUGE:
                if (tempsEcoule >= DUREE_ROUGE) {
                    couleur = CouleurFeu.VERT;
                    tempsEcoule = 0;
                }
                break;
        } 
    }
     public void reinitialiser() {
        this.couleur = couleurInitiale;
        this.tempsEcoule = 0;
    }
    
     public int getTempsEcoule() {
        return tempsEcoule;
    }

    public boolean estVert() {
        return couleur == CouleurFeu.VERT;
    }

    public boolean estRouge() {
        return couleur == CouleurFeu.ROUGE;}

    public CouleurFeu getCouleur() { return couleur; }
    
    @Override
    public String toString() {
        return couleur + " (" + tempsEcoule + " s)";
    }
    
    
        
        
        
        
        
        
        
        
        
        
}