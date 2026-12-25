import java.util.ArrayList;

/** @author Cami */
public class VehiculeUrgence extends Vehicule {
    public VehiculeUrgence(String immatriculation, double vitesseMax, double vitesseHabituelle,
                           boolean grilleFeux, ArrayList<Route> itineraire) {
        super(immatriculation, vitesseMax, vitesseHabituelle, grilleFeux, itineraire);
    }

    @Override
    public double vitesseLegale(Route route) {
        return route.getVitesseLimite() * 1.3;
    }

    @Override
    public boolean estUrgence() { return true; }

    @Override
    public void commettre(Route route, TypeInfraction type) {
        // un vehicule d urgence ne commet pas d infraction
    }
}