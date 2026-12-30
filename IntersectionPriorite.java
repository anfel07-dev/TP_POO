import java.util.ArrayList;
import java.util.List;

/**
 * Représente une intersection à priorité possédant éventuellement une route principale.
 * Un véhicule venant d'une route secondaire ne peut traverser que si aucun véhicule
 * n'attend sur la route principale (sauf s'il s'agit d'un véhicule d'urgence).
 *
 * @author Anfel
 */
public class IntersectionPriorite extends Intersection {
    private Route routePrincipale;

    /**
     * Crée une intersection à priorité sans route principale définie
     * (par exemple une entrée de quartier, ou avant l'ajout des routes).
     */
    public IntersectionPriorite(String code, String nom) {
        super(code, nom);
        this.routePrincipale = null;
    }

    /**
     * Crée une intersection à priorité avec sa route principale.
     */
    public IntersectionPriorite(String code, String nom, Route routePrincipale) {
        super(code, nom);
        this.routePrincipale = routePrincipale;
    }

    public Route getRoutePrincipale() {
        return routePrincipale;
    }

    /**
     * Définit ou modifie la route principale de l'intersection.
     * La route (si non nulle) doit déjà figurer parmi les routes entrantes.
     */
    public void setRoutePrincipale(Route routePrincipale) {
        if (routePrincipale != null && !routesEntrantes.contains(routePrincipale)) {
            throw new IllegalArgumentException(
                    "La route " + routePrincipale.getCode()
                    + " n'arrive pas à l'intersection " + getCode() + ".");
        }
        this.routePrincipale = routePrincipale;
    }

    /**
     * Applique la règle de priorité :
     * - les véhicules d'urgence en tête de file traversent toujours ;
     * - la route principale a priorité sur toutes les routes secondaires ;
     * - une route secondaire ne passe que si aucun véhicule n'attendait
     *   au bout de la route principale au début de cette seconde.
     */
    @Override
    public List<Vehicule> traiterTraversees(int temps) {
        List<Vehicule> traverses = new ArrayList<>();
        boolean principaleOccupee = (routePrincipale != null && routePrincipale.VehiculesEnAttente());

        for (Route route : routesEntrantes) {
            Vehicule premier = route.premierEnAttente();
            if (premier == null) {
                continue;
            }

            boolean estPrincipale = (route == routePrincipale);
            boolean autorise = premier.estUrgence() || estPrincipale || !principaleOccupee;

            if (autorise) {
                Vehicule traverse = faireTraverser(route);
                if (traverse != null) {
                    traverses.add(traverse);
                }
            }
        }

        return traverses;
    }

    @Override
    public String toString() {
        String infoPrincipale = (routePrincipale != null)
                ? routePrincipale.getCode()
                : "aucune";
        return super.toString() + " [à priorité, principale : " + infoPrincipale + "]";
    }
}