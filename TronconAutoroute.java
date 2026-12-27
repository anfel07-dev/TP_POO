
/** @author Anfel */

public class TronconAutoroute extends Route {

    private int vitesseMin;

    public TronconAutoroute(String code, String nom,
                            int longueur, int vitesseLimite,
                            Intersection debut, Intersection fin,
                            int vitesseMinimale) {

        super(code, nom, longueur, vitesseLimite, debut, fin);

        this.vitesseMin = vitesseMin;
    }

    public int getVitesseMinimale() {
        return vitesseMin;
    }

    @Override
public boolean estAutorisee(Vehicule v) {
    if (v.estUrgence()) return true;
    return v.getVitesseMax() >= vitesseMin && v.vitesseLegale(this) >= vitesseMin;
}
}
