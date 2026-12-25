import java.util.ArrayList;

/** @author Cami */
public class VehiculePrive extends Vehicule {
    public VehiculePrive(String immatriculation, double vitesseMax, double vitesseHabituelle,
                         boolean grilleFeux, ArrayList<Route> itineraire) {
        super(immatriculation, vitesseMax, vitesseHabituelle, grilleFeux, itineraire);
    }

    @Override
    public double vitesseLegale(Route route) {
        return route.getVitesseLimite();
    }
}