
/**
 * Write a description of class feu_tricolor here.
 *
 * @author (Anfel)
 * @version (a version number or a date)
 */


public class FeuSignalisation {
    private CouleurFeu couleur;   // CouleurFeu : dans CouleurFeu.java
    private int secondes;         // temps passé dans la couleur actuelle

    // Appelé par : IntersectionFeux (création des deux feux)
    public FeuSignalisation(CouleurFeu couleurDepart) {
        this.couleur = couleurDepart;
        this.secondes = 0;
    }

    // Appelée par : IntersectionFeux.mettreAJourFeux()
    public void mettreAJourCouleur() {
        secondes++;
        if (couleur == CouleurFeu.VERT && secondes == 30) {
            changer(CouleurFeu.ORANGE);   // changer : définie ci-dessous
        } else if (couleur == CouleurFeu.ORANGE && secondes == 5) {
            changer(CouleurFeu.ROUGE);
        } else if (couleur == CouleurFeu.ROUGE && secondes == 35) {
            changer(CouleurFeu.VERT);
        }
    }

    // Appelée par : mettreAJourCouleur()
    private void changer(CouleurFeu nouvelle) {
        couleur = nouvelle;
        secondes = 0;
    }

    // Appelée par : IntersectionFeux.peutTraverser()
    public boolean estVert() { return couleur == CouleurFeu.VERT; }

    // Appelée par : IntersectionFeux.afficherFeux()
    public CouleurFeu getCouleur() { return couleur; }
}