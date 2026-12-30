import java.util.ArrayList;

/** @author Cami */
public abstract class Vehicule {
    private String immatriculation;
    private double vitesseMax;
    private double vitesseHabituelle;
    private boolean grilleFeux;
    private ArrayList<Route> itineraire;
    private int indexRoute;
    private double position;
    private int tempsArrivee;
    // le dernier deplacement, lu par les controles
    private Route routeDeplacement;
    private double debutDeplacement;
    private double finDeplacement;
    private ArrayList<Infraction> infractionsCommises;

    public Vehicule(String immatriculation, double vitesseMax, double vitesseHabituelle,
                    boolean grilleFeux, ArrayList<Route> itineraire) {
        this.immatriculation = immatriculation;
        this.vitesseMax = vitesseMax;
        this.vitesseHabituelle = vitesseHabituelle;
        this.grilleFeux = grilleFeux;
        this.itineraire = itineraire;
        this.indexRoute = 0;
        this.position = 0;
        this.infractionsCommises = new ArrayList<Infraction>();
    }

    public abstract double vitesseLegale(Route route);

    public void deplacer(int temps) {
        Route route = getRouteActuelle();
        routeDeplacement = route;
        debutDeplacement = position;
        if (position < route.getLongueur()) {
            position = position + vitesseHabituelle * 1000 / 3600;
            if (position >= route.getLongueur()) {
                position = route.getLongueur();
                tempsArrivee = temps;
            }
        }
        finDeplacement = position;

        if (getVitesseReelle() > vitesseLegale(route)) {
            commettre(route, TypeInfraction.SPEEDING);
        }
        if (getVitesseReelle() > 0 && !route.estAutorisee(this)) {
            commettre(route, TypeInfraction.PROHIBITED_ROAD);
        }
    }

    public void commettre(Route route, TypeInfraction type) {
        for (Infraction i : infractionsCommises) {
            if (i.getRoute() == route && i.getType() == type) {
                return; // deja notee
            }
        }
        infractionsCommises.add(new Infraction(0, this, route, type, null, 0));
    }

    public boolean aDepasse(Route route, double p) {
        return routeDeplacement == route && finDeplacement > debutDeplacement
                && debutDeplacement <= p && p <= finDeplacement;
    }

    public double getVitesseReelle() {
        double vitesse = (finDeplacement - debutDeplacement) * 3.6;
        return Math.round(vitesse * 100) / 100.0;
    }

    public void passerRouteSuivante() {
        indexRoute++;
        position = 0;
    }

    public Route getRouteActuelle() { return itineraire.get(indexRoute); }
    public boolean estSurDerniereRoute() { return indexRoute == itineraire.size() - 1; }
    public boolean estAuBout() { return position >= getRouteActuelle().getLongueur(); }

    public String getImmatriculation() { return immatriculation; }
    public double getVitesseMax() { return vitesseMax; }
    public double getVitesseHabituelle() { return vitesseHabituelle; }
    public boolean isGrilleFeux() { return grilleFeux; }
    public ArrayList<Route> getItineraire() { return itineraire; }
    public double getPosition() { return position; }
    public int getTempsArrivee() { return tempsArrivee; }
    public ArrayList<Infraction> getInfractionsCommises() { return infractionsCommises; }

    public boolean estPoidsLourd() { return false; }
    public boolean estUrgence() { return false; }
    //ajouter reinitialiser 
    
    public void reinitialiser() {
    this.indexRoute = 0;
    this.position = 0;
    this.tempsArrivee = 0;
    this.routeDeplacement = null;
    this.debutDeplacement = 0;
    this.finDeplacement = 0;
    this.infractionsCommises.clear();
}
}