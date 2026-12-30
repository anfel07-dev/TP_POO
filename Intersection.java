

public abstract class Intersection {
    public FeuSignalisation getFeu(Route route) {
        return null;   // pas de feux par défaut
    }
}

/**
 * Write a description of class Intersection here.
 *
 * @author (your Anfel)
 * @version (a version number or a date)
 */
import java.util.ArrayList ; 

public abstract  class Intersection
{
    
   private String code ;  
   private String nom ; 
   private ArrayList<Route> routesEntrantes = new ArrayList<>() ; 
   
   
   public Intersection ( String code , String nom ) {
       this.code = code ; 
    this.nom =  nom ; 
}

 public void ajouterRouteEntrante(Route r) {
        routesEntrantes.add(r);
    }
    
 public void traiterTraaversees () {
     
     for( Route route : routesEntrantes  ) {
         Vehicule v = route.premierEnAttente()  ; 
         if (v != null && (v.estUrgence() || peutTraverser(route))) {
                faireTraverser(route); }}   
}

public void faireTraverser ( Route route ) {
    Vehicule v = route.supprimerPremier() ; 
    v.passerRouteSuivante () ; 
    v.getRouteActuelle().entrer(v) ; 
}

protected abstract boolean peutTraverser(Route provenance);


 public ArrayList<Route> getRoutesEntrantes() { return routesEntrantes; }
    public String getCode() { return code; }
    public String getNom() { return nom; }
    
 public FeuSignalisation getFeu(Route route) {
        return null;   // pas de feux par défaut   
    
    



}}
