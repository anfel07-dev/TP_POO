import java.util.ArrayList;
import java.util.List;

/**
 * Classe abstraite représentant une intersection du quartier.
 * Conserve ses routes entrantes dans l'ordre exact de leur ajout au quartier.
 *
 * @author Anfel
 */
public abstract class Intersection {
    private String code;
    private String nom;
    protected List<Route> routesEntrantes;

    public Intersection(String code, String nom) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Le code de l'intersection ne peut pas être vide.");
        }
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de l'intersection ne peut pas être vide.");
        }
        this.code = code;
        this.nom = nom;
        this.routesEntrantes = new ArrayList<>();
    }

    public String getCode() {
        return code;
    }

    public String getNom() {
        return nom;
    }

    public List<Route> getRoutesEntrantes() {
        return new ArrayList<>(routesEntrantes);
    }

    /**
     * Ajoute une route arrivant à cette intersection (dans l'ordre d'ajout au quartier).
     */
    public void ajouterRouteEntrante(Route route) {
        if (route != null && !routesEntrantes.contains(route)) {
            routesEntrantes.add(route);
        }
    }

    /**
     * Fait traverser le premier véhicule en file d'attente sur la route donnée :
     * - le retire de la file et de l'ancienne route ;
     * - mémorise la traversée pour une éventuelle caméra de feu rouge ;
     * - le place instantanément à la position 0 de la route suivante.
     */
    protected Vehicule faireTraverser(Route route) {
        Vehicule v = route.supprimerPremier();
        if (v == null) {
            return null;
        }
        route.enregistrerTraversee(v);
        if (!v.estSurDerniereRoute()) {
            v.passerRouteSuivante();
            v.getRouteActuelle().entrer(v);
        }
        return v;
    }

    /**
     * Applique la règle de passage propre à ce type d'intersection à la seconde donnée
     * et retourne la liste des véhicules ayant traversé.
     */
    public abstract List<Vehicule> traiterTraversees(int temps);
     public void reinitialiser() {
        // Rien à réinitialiser par défaut
    }
    public FeuSignalisation getFeu(Route route) {
    return null;
}
    @Override
    public String toString() {
        return code + " (" + nom + ")";
    }
}