/** @author Cami */
public class AgentControle extends AgentPolice implements UniteControle {
    private Route route;
    private int position;

    public AgentControle(int matricule, String nom, Route route, int position) {
        super(matricule, nom);
        this.route = route;
        this.position = position;
    }

    @Override
    public void detecter(int temps, RegistreInfractions registre) {
        for (Vehicule v : route.getVehiculesDeLaSeconde()) {
            if (v.aDepasse(route, position)) {
                double vitesse = v.getVitesseReelle();
                if (vitesse > v.vitesseLegale(route)) {
                    registre.ajouter(new Infraction(temps, v, route,
                            TypeInfraction.SPEEDING, this, vitesse));
                }
                if (!v.estUrgence() && !route.estAutorisee(v)) {
                    registre.ajouter(new Infraction(temps, v, route,
                            TypeInfraction.PROHIBITED_ROAD, this, vitesse));
                }
            }
        }
    }

    @Override
    public String getDescription() {
        return "Officer " + getNom() + " (" + route.getCode() + " at " + position + " m)";
    }
}