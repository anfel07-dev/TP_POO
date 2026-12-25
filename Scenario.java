import java.util.ArrayList;

/** @author Cami */
public class Scenario {
    private ArrayList<Vehicule> vehicules;

    public Scenario() {
        vehicules = new ArrayList<Vehicule>();
    }

    public void ajouterVehicule(Vehicule v)
            throws ItineraireInvalideException, VitesseInvalideException {
        if (v.getVitesseHabituelle() <= 0 || v.getVitesseHabituelle() > v.getVitesseMax()) {
            throw new VitesseInvalideException("Vitesse invalide : " + v.getImmatriculation());
        }
        ArrayList<Route> itineraire = v.getItineraire();
        for (int k = 1; k < itineraire.size(); k++) {
            if (itineraire.get(k - 1).getFin() != itineraire.get(k).getDebut()) {
                throw new ItineraireInvalideException(
                        "Itineraire non continu : " + v.getImmatriculation());
            }
        }
        vehicules.add(v);
    }

    public ArrayList<Vehicule> getVehicules() { return vehicules; }
}