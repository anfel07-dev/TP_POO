
import java.util.ArrayList;
/**
 * Write a description of class agent_circulation here.
 *
 * @author (Anfel)
 * @version (a version number or a date)
 */
public class AgentCirculation extends AgentPolice

{
   
   public AgentCirculation(int matricule, String nom) {
        super(matricule, nom);   // constructeur défini dans Policier
    } 
    
    
    public Route autoriser (ArrayList<Route>  routesEntrantes ) {
        
        Route choisie = null ; 
        int meilleurTemps = 0 ; 
        
        for (Route route : routesEntrantes ) {
            Vehicule v = route.premierEnAttente() ;
            if (v!= null ) {
               if (choisie == null || v.getTempsArrivee() < meilleurTemps) {
                    choisie = route;
                    meilleurTemps = v.getTempsArrivee();}  
            }
        }
        return choisie ; 
        
    }
    
    
    
    
    
    
    

}