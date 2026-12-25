import java.util.ArrayList;

/** @author Cami */
public class VehiculeLourd extends Vehicule {
    public VehiculeLourd(String immatriculation, double vitesseMax, double vitesseHabituelle,
                         boolean grilleFeux, ArrayList<Route> itineraire) {
        super(immatriculation, vitesseMax, vitesseHabituelle, grilleFeux, itineraire);
    }

    @Override
    public double vitesseLegale(Route route) {
        return route.getVitesseLimite() * 0.8;
    }

    @Override
    public boolean estPoidsLourd() { return true; }
}