
/**
 * Write a description of class intersection_à_priorité here.
 *
 * @author (Anfel )
 * @version (a version number or a date)
 */
public class IntersectionPriorite extends Intersection 
{
    private Route routePrincipale ; 
    
    
    public IntersectionPriorite(String code, String nom) {
        super(code, nom);   
    }
    
    public void definirRoutePrincipale(Route r) {
        routePrincipale = r;
    }
    
    
     @Override
    protected boolean peutTraverser(Route provenance) {
        // pas de route principale, ou on vient d'elle : on passe
        if (routePrincipale == null || provenance == routePrincipale) {
            return true;
        }
        // sinon, seulement si personne n'attend sur la principale
        
        return !routePrincipale.VehiculesEnAttente();
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}