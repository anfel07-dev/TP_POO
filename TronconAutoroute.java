/**
 * Représente un tronçon d'autoroute caractérisé par une vitesse minimale obligatoire.
 *
 * @author Anfel
 */
public class TronconAutoroute extends Route {
    private double vitesseMin;

    /**
     * Crée un tronçon d'autoroute avec sa vitesse limite et sa vitesse minimale.
     */
 
    public TronconAutoroute(String code, String nom, Intersection intersectionDepart,
                            Intersection intersectionArrivee, double longueur,
                            double vitesseLimite, double vitesseMin) {
        super(code, nom, intersectionDepart, intersectionArrivee, longueur, vitesseLimite);
        if (vitesseMin < 0) {
            throw new IllegalArgumentException("La vitesse minimale ne peut pas être négative.");
        }
        if (vitesseMin > vitesseLimite) {
            throw new IllegalArgumentException("La vitesse minimale ne peut pas dépasser la vitesse limite.");
        }
        this.vitesseMin = vitesseMin;
    }
    
    @Override
    public boolean estAutorisee(Vehicule v) {
        if (v == null) {
            return false;
        }
        if (v.estUrgence()) {
            return true;
        }
        return v.getVitesseMax() >= vitesseMin && v.vitesseLegale(this) >= vitesseMin;
    }
    
    
    @Override
    public String toString() {
        return super.toString() + " | autoroute (min " + vitesseMin + " km/h)";
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}