/** @author Cami */
public class Infraction {
    private int temps;
    private Vehicule vehicule;
    private Route route;
    private TypeInfraction type;
    private UniteControle unite;
    private double vitesse;

    public Infraction(int temps, Vehicule vehicule, Route route, TypeInfraction type,
                      UniteControle unite, double vitesse) {
        this.temps = temps;
        this.vehicule = vehicule;
        this.route = route;
        this.type = type;
        this.unite = unite;
        this.vitesse = vitesse;
    }

    public Vehicule getVehicule() { return vehicule; }
    public Route getRoute() { return route; }
    public TypeInfraction getType() { return type; }
    public UniteControle getUnite() { return unite; }

    @Override
    public String toString() {
        String texte = temps + " | " + vehicule.getImmatriculation() + " | "
                + route.getCode() + " | " + type + " | " + unite.getDescription();
        if (type == TypeInfraction.SPEEDING) {
            texte = texte + " | " + vitesse + " km/h";
        }
        return texte;
    }
}