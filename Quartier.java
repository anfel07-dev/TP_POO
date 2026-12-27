/** @author Anfel  */

import java.util.ArrayList;
import java.util.List;
public class Quartier
{
    private List<Intersection> intersections ; 
    private List<Route> routes ; 
    
    
    public Quartier() {
    routes = new ArrayList<>();
    intersections = new ArrayList<>();
}


    public void ajouterIntersection(Intersection i ) {
        intersections.add(i) ;
    }
    public void ajouterRoute (Route r ){
        routes.add(r) ; 
    }
    public  List<Intersection> getIntersections() {
        return intersections ; 
    }
    
    public  List<Route> getroute() {
        return routes ; 
    }
    
    public void displayNetwork() {

    System.out.println("=== NETWORK ===");

    System.out.println("Intersections:");

    for (Intersection i : intersections) {
        System.out.println(i);
    }

    System.out.println("Roads:");

    for (Route r : routes) {
        System.out.println(r);
    }
}


    
    
    
    
    
    
}