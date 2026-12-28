
/**
 * Write a description of class feu_tricolor here.
 *
 * @author (Anfel)
 * @version (a version number or a date)
 */
public class Feu 

{
    private CouleurFeu  couleur ; 
    private int secondes ;  //temps passé dans la couleur actuelle 

    public Feu (CouleurFeu  couleurDepart ) {
         this.couleur = couleurDepart;
        this.secondes = 0;
        
    }
    
    private void changer ( CouleurFeu  nouvelle ){
        couleur = nouvelle ; 
        secondes =  0 ; 
        
    }
    
    
    public void mettreAJourCouleur () {
        secondes ++ ; 
        if ( couleur == CouleurFeu.VERT && secondes == 30  ) {
            changer(CouleurFeu.ORANGE ) ; }
            
            else if ( couleur == CouleurFeu.ORANGE && secondes == 5 ) {
            changer(CouleurFeu.ROUGE ) ; }
            else if ( couleur == CouleurFeu.ROUGE  && secondes == 35) {
            changer(CouleurFeu.VERT ) ; }
            
    }
    
    public boolean estVert() { return couleur == CouleurFeu.VERT; }
    public CouleurFeu getCouleur() { return couleur; }
    
    
}