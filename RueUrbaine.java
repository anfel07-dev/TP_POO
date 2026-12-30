/**
 * Représente une rue urbaine pouvant être fermée aux poids lourds.
 *
 * @author Anfel
 */
public class RueUrbaine extends Route {
    private boolean fermeeAuxPoidsLourds;

    /**
     * Crée une rue urbaine ouverte aux poids lourds par défaut.
     */
    public RueUrbaine(String code, String nom, Intersection intersectionDepart,
                      Intersection intersectionArrivee, double longueur, double vitesseLimite) {
        this(code, nom, intersectionDepart, intersectionArrivee, longueur, vitesseLimite, false);
    }

    /**
     * Crée une rue urbaine en précisant si elle est fermée aux poids lourds.
     */
    public RueUrbaine(String code, String nom, Intersection intersectionDepart,
                      Intersection intersectionArrivee, double longueur, double vitesseLimite,
                      boolean fermeeAuxPoidsLourds) {
        super(code, nom, intersectionDepart, intersectionArrivee, longueur, vitesseLimite);
        this.fermeeAuxPoidsLourds = fermeeAuxPoidsLourds;
    }

    public boolean isFermeeAuxPoidsLourds() {
        return fermeeAuxPoidsLourds;
    }

    public void fermerAuxPoidsLourds() {
        this.fermeeAuxPoidsLourds = true;
    }

    public void ouvrirAuxPoidsLourds() {
        this.fermeeAuxPoidsLourds = false;
    }

    @Override
    public boolean estAutorisee(Vehicule v) {
        if (v == null) {
            return false;
        }
        if (v.estUrgence()) {
            return true;
        }
        return !(fermeeAuxPoidsLourds && v.estPoidsLourd());
    }

    @Override
    public String toString() {
        String etat = fermeeAuxPoidsLourds ? " [fermée aux poids lourds]" : "";
        return super.toString() + " | rue urbaine" + etat;
    }
}