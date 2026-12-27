
public class Intersection 
{
   private String code  ; 
   private String nom ; 
   public  List<Route> routesArrivante () ; 
   
   
   
   
   public void ajouterRouteArrivante (Route r ) ; 
   public  List<Route> getRoutesArrivante() ; 
   public void faireTaverser (int time ) ; 
   protected abstract boolean peutTraverser (Vehicule v , Route r ) ; 
   
   
   
}