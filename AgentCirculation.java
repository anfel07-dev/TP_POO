
<<<<<<< HEAD
/**
 * Write a description of class AgentCirculation here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class AgentCirculation
{
    // instance variables - replace the example below with your own
    private int x;

    /**
     * Constructor for objects of class AgentCirculation
     */
    public AgentCirculation()
    {
        // initialise instance variables
        x = 0;
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public int sampleMethod(int y)
    {
        // put your code here
        return x + y;
    }

=======
>>>>>>> 8016ffd39b7a81c8a148177010697bf4316bf2f3
import java.util.ArrayList;
/**
 * Write a description of class agent_circulation here.
 *
 * @author (Anfel)
 * @version (a version number or a date)
 */
public class AgentCirculation extends Policier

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
    
    
    
    
    
    
    
<<<<<<< HEAD
=======

>>>>>>> 8016ffd39b7a81c8a148177010697bf4316bf2f3
}