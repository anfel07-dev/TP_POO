import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Classe abstraite représentant une route à sens unique entre deux intersections.
 *
 * @author Anfel
 */
public abstract class Route {
    private String code;
    private String nom;
    private double longueur;
    private double vitesseLimite;
    private Intersection intersectionDepart;
    private Intersection intersectionArrivee;
    private List<Vehicule> vehiculesEnRoute;
    private LinkedList<Vehicule> queue;
    private List<Vehicule> vehiculesAyantCircule;
    private Vehicule vehiculeTraverse;

    public Route(String code, String nom, Intersection intersectionDepart,
                 Intersection intersectionArrivee, double longueur, double vitesseLimite) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Le code de la route ne peut pas être vide.");
        }
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de la route ne peut pas être vide.");
        }
        if (intersectionDepart == null || intersectionArrivee == null) {
            throw new IllegalArgumentException("Les intersections de départ et d'arrivée doivent être définies.");
        }
        if (longueur <= 0) {
            throw new IllegalArgumentException("La longueur de la route doit être strictement positive.");
        }
        if (vitesseLimite <= 0) {
            throw new IllegalArgumentException("La vitesse limite de la route doit être strictement positive.");
        }

        this.code = code;
        this.nom = nom;
        this.intersectionDepart = intersectionDepart;
        this.intersectionArrivee = intersectionArrivee;
        this.longueur = longueur;
        this.vitesseLimite = vitesseLimite;

        this.vehiculesEnRoute = new ArrayList<>();
        this.queue = new LinkedList<>();
        this.vehiculesAyantCircule = new ArrayList<>();
        this.vehiculeTraverse = null;
    }

    public String getCode() { return code; }
    public String getNom() { return nom; }
    public double getLongueur() { return longueur; }
    public double getVitesseLimite() { return vitesseLimite; }
    public Intersection getDebut() { return intersectionDepart; }
    public Intersection getFin() { return intersectionArrivee; }

    public List<Vehicule> getVehiculesEnRoute() {
        return new ArrayList<>(vehiculesEnRoute);
    }

    public List<Vehicule> getQueue() {
        return new ArrayList<>(queue);
    }

    public List<Vehicule> getVehiculesAyantCircule() {
        return new ArrayList<>(vehiculesAyantCircule);
    }

    public Vehicule getVehiculeTraverse() {
        return vehiculeTraverse;
    }

    /**
     * Ajoute un véhicule sur la route (en conservant l'ordre d'entrée dans vehiculesEnRoute).
     */
    public void entrer(Vehicule v) {
        if (v != null && !vehiculesEnRoute.contains(v)) {
            vehiculesEnRoute.add(v);
        }
    }

    /**
     * Retire un véhicule de la route et de la file d'attente (sortie du quartier).
     */
    public void retirerVehicule(Vehicule v) {
        if (v != null) {
            vehiculesEnRoute.remove(v);
            queue.remove(v);
        }
    }

    /**
     * Ajoute un véhicule en file d'attente au bout de la route en utilisant
     * v.estUrgence() et v.getTempsArrivee() fournis par Vehicule.
     * Les urgences passent devant les véhicules normaux (derrière les urgences
     * déjà en attente) ; les arrivées simultanées sont départagées par l'ordre
     * d'entrée sur la route.
     */
    public void addQueue(Vehicule v) {
        if (v == null || queue.contains(v)) {
            return;
        }
        boolean urgence = v.estUrgence();
        int tempsArrivee = v.getTempsArrivee();
        int ordreV = vehiculesEnRoute.indexOf(v);

        int i = queue.size();
        for (int j = 0; j < queue.size(); j++) {
            Vehicule courant = queue.get(j);
            boolean courantUrgence = courant.estUrgence();

            if (urgence && !courantUrgence) {
                i = j;
                break;
            }
            if (urgence == courantUrgence) {
                if (tempsArrivee < courant.getTempsArrivee()) {
                    i = j;
                    break;
                }
                int ordreCourant = vehiculesEnRoute.indexOf(courant);
                if (tempsArrivee == courant.getTempsArrivee()
                        && ordreV != -1 && ordreCourant != -1
                        && ordreV < ordreCourant) {
                    i = j;
                    break;
                }
            }
        }
        queue.add(i, v);
    }

    public Vehicule premierEnAttente() {
        return queue.peekFirst();
    }

    public Vehicule supprimerPremier() {
        Vehicule premier = queue.pollFirst();
        if (premier != null) {
            vehiculesEnRoute.remove(premier);
        }
        return premier;
    }

    public boolean VehiculesEnAttente() {
        return !queue.isEmpty();
    }

    public void enregistrerCirculation(Vehicule v) {
        if (v != null && !vehiculesAyantCircule.contains(v)) {
            vehiculesAyantCircule.add(v);
        }
    }

    public void enregistrerTraversee(Vehicule v) {
        this.vehiculeTraverse = v;
    }

    public void reinitialiserSuiviSeconde() {
        vehiculesAyantCircule.clear();
        vehiculeTraverse = null;
    }

    public void vider() {
        vehiculesEnRoute.clear();
        queue.clear();
        vehiculesAyantCircule.clear();
        vehiculeTraverse = null;
    }

    public abstract boolean estAutorisee(Vehicule v);
    public List<Vehicule> getVehiculesDeLaSeconde() {
    return new ArrayList<>(vehiculesAyantCircule);
}

    @Override
    public String toString() {
        return code + " (" + nom + ") : "
                + intersectionDepart.getCode() + " -> " + intersectionArrivee.getCode()
                + " | " + longueur + " m | limite " + vitesseLimite + " km/h";
    }
}