/** @author Cami */
public class Radar implements UniteControle {
    private Route route;
    private int position;
    private double tolerance;

    public Radar(Route route, int position, double tolerance) {
        this.route = route;
        this.position = position;
        this.tolerance = tolerance;
    }

    @Override
    public void detecter(int temps, RegistreInfractions registre) {
        for (Vehicule v : route.getVehiculesDeLaSeconde()) {
            double vitesse = v.getVitesseReelle();
            if (v.aDepasse(route, position) && vitesse > v.vitesseLegale(route) + tolerance) {
                registre.ajouter(new Infraction(temps, v, route,
                        TypeInfraction.SPEEDING, this, vitesse));
            }
        }
    }

    @Override
    public String getDescription() {
        return "Radar " + route.getCode() + " at " + position + " m";
    }
}