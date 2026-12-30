
/** @author (Anfel)*/
import java.util.ArrayList;
public class IntersectionFeux extends Intersection 
{
    private FeuSignalisation premierFeu = new FeuSignalisation(CouleurFeu.VERT);
private FeuSignalisation secondFeu = new FeuSignalisation(CouleurFeu.ROUGE);


    
    
    
    private ArrayList<Route> routesPremierFeu = new ArrayList<>() ; 
    
     public IntersectionFeux(String code, String nom) {
        super(code, nom);                 
    }
    
     public void associerAuPremierFeu(Route r) {
    routesPremierFeu.add(r);   
    }
    
    
    public FeuSignalisation getFeu(Route r ) {
        if(routesPremierFeu.contains(r)) {
            return premierFeu ; //si la route est dans la list 
            }
         return secondFeu ;         }

    public void mettreAJourFeux() {
        
        premierFeu.mettreAJourCouleur() ; 
        secondFeu.mettreAJourCouleur() ;
    }

    @Override
    protected boolean peutTraverser(Route provenance) {
     Vehicule v =  provenance.premierEnAttente () ;
     
return v.isGrilleFeux() || getFeu(provenance).estVert();//si la voiture grille le feu ou vien le feu est vert 
}
    


public void afficherFeux() {
    System.out.println(getCode() + " : feu 1 = " + premierFeu.getCouleur()
            + ", feu 2 = " + secondFeu.getCouleur());
} //pour le menu 
       
    

}

