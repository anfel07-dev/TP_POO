/** @author Anfel  */
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public abstract class Route {
    private String code;
    private String nom;
    private int longueur;
    private int vitesseLimite;
    private Intersection debut;
    private Intersection fin;
    private List<Vehicule> vehicules = new ArrayList<>();
    private LinkedList<Vehicule> queue = new LinkedList<>();
    private List<Vehicule> vehiculesDeLaSeconde = new ArrayList<>(); 
    private Vehicule vehiculeTraverse;                               

    public Route(String code, String nom, int longueur, int vitesseLimite,
                 Intersection debut, Intersection fin) {
        this.code = code;
        this.nom = nom;
        this.longueur = longueur;
        this.vitesseLimite = vitesseLimite;
        this.debut = debut;
        this.fin = fin;
    }

    public String getCode() { return code; }
    public String getNom() { return nom; }
    public double getLongueur() { return longueur; }
    public double getVitesseLimite() { return vitesseLimite; }
    public Intersection getDebut() { return debut; }
    public Intersection getFin() { return fin; }

    public void entrer(Vehicule v) { vehicules.add(v); }

    public void addQueue(Vehicule v) {
        if (v instanceof VehiculeUrgence) {
            int i = 0;
            while (i < queue.size() && queue.get(i) instanceof VehiculeUrgence) {
                i++;
            }
            queue.add(i, v);
        } else {
            queue.add(v);
        }
    }
<<<<<<< HEAD

    public Vehicule getFirstWaiting() { return queue.peekFirst(); }
    public Vehicule removeFirstWaiting() { return queue.pollFirst(); }
    public boolean VehiculesEnAttente() { return !queue.isEmpty(); }

=======
    public Vehicule premierEnAttente ()   {
        return queue.peekFirst();
    }
    public Vehicule supprimerPremier()  {
        return queue.pollFirst();
    }
    public boolean VehiculesEnAttente ()  {
        return !queue.isEmpty();
    }
>>>>>>> dbb803d8e218273456c50be8bff0b16121306700
    
    public List<Vehicule> getVehiculesDeLaSeconde() {
        return vehiculesDeLaSeconde;
    }

    
    public Vehicule getVehiculeTraverse() {
        return vehiculeTraverse;
    }

    public abstract boolean estAutorisee(Vehicule v);
}