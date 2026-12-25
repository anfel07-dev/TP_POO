/** @author Cami */
public class CameraFeuRouge implements UniteControle {
    private Route route;
    private FeuSignalisation feu;

    public CameraFeuRouge(Route route) {
        this.route = route;
        this.feu = route.getFin().getFeu(route); // null s il n y a pas de feux
    }

    public FeuSignalisation getFeu() { return feu; }

    @Override
    public void detecter(int temps, RegistreInfractions registre) {
        Vehicule v = route.getVehiculeTraverse();
        if (v != null && feu.getCouleur() == CouleurFeu.ROUGE) {
            registre.ajouter(new Infraction(temps, v, route,
                    TypeInfraction.RED_LIGHT, this, 0));
        }
    }

    @Override
    public String getDescription() {
        return "Camera at the end of " + route.getCode();
    }
}