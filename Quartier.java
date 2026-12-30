import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Représente le quartier fixe composé d'intersections et de routes à sens unique.
 * Conserve l'ordre exact d'ajout des routes et fournit les affichages du réseau.
 *
 * @author Anfel
 */
public class Quartier {
    private List<Intersection> intersections;
    private List<Route> routes;

    public Quartier() {
        this.intersections = new ArrayList<>();
        this.routes = new ArrayList<>();
    }

    /**
     * Ajoute une intersection au quartier en vérifiant l'unicité de son code.
     */
    public void ajouterIntersection(Intersection intersection) {
        if (intersection == null) {
            throw new IllegalArgumentException("L'intersection ne peut pas être nulle.");
        }
        if (trouverIntersection(intersection.getCode()) != null) {
            throw new IllegalArgumentException(
                    "Une intersection avec le code " + intersection.getCode() + " existe déjà.");
        }
        intersections.add(intersection);
    }

    /**
     * Ajoute une route au quartier et l'inscrit automatiquement comme route entrante
     * de son intersection d'arrivée (dans l'ordre exact d'ajout au quartier).
     */
    public void ajouterRoute(Route route) {
        if (route == null) {
            throw new IllegalArgumentException("La route ne peut pas être nulle.");
        }
        if (trouverRoute(route.getCode()) != null) {
            throw new IllegalArgumentException(
                    "Une route avec le code " + route.getCode() + " existe déjà.");
        }
        if (!intersections.contains(route.getDebut()) || !intersections.contains(route.getFin())) {
            throw new IllegalArgumentException(
                    "Les intersections de départ et d'arrivée de la route "
                    + route.getCode() + " doivent déjà appartenir au quartier.");
        }
        routes.add(route);
        route.getFin().ajouterRouteEntrante(route);
    }

    public Intersection trouverIntersection(String code) {
        if (code == null) {
            return null;
        }
        String cible = code.trim();
        for (Intersection inter : intersections) {
            if (inter.getCode().equalsIgnoreCase(cible)) {
                return inter;
            }
        }
        return null;
    }

    public Route trouverRoute(String code) {
        if (code == null) {
            return null;
        }
        String cible = code.trim();
        for (Route route : routes) {
            if (route.getCode().equalsIgnoreCase(cible)) {
                return route;
            }
        }
        return null;
    }

    /**
     * Ferme une rue urbaine aux poids lourds (pendant la phase de construction du quartier).
     */
    public void fermerRueAuxPoidsLourds(String codeRoute) {
        Route route = trouverRoute(codeRoute);
        if (route == null) {
            throw new IllegalArgumentException("Route introuvable : " + codeRoute);
        }
        if (!(route instanceof RueUrbaine)) {
            throw new IllegalArgumentException(
                    "La route " + codeRoute + " n'est pas une rue urbaine et ne peut pas être fermée aux poids lourds.");
        }
        ((RueUrbaine) route).fermerAuxPoidsLourds();
    }

    public List<Intersection> getIntersections() {
        return new ArrayList<>(intersections);
    }

    public List<Route> getRoutes() {
        return new ArrayList<>(routes);
    }

    /**
     * Vide toutes les routes et remet tous les feux dans leur état de départ (t = 0)
     * afin de relancer une simulation avec un autre placement.
     */
    public void reinitialiserReseau() {
        for (Route route : routes) {
            route.vider();
        }
        for (Intersection inter : intersections) {
            inter.reinitialiser();
        }
    }

    /**
     * Retourne une représentation textuelle complète du réseau (intersections et routes).
     */
    public String afficherReseau() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== INTERSECTIONS ===\n");
        for (Intersection inter : intersections) {
            sb.append("  - ").append(inter).append("\n");
        }
        sb.append("=== ROUTES ===\n");
        for (Route route : routes) {
            sb.append("  - ").append(route).append("\n");
        }
        return sb.toString();
    }

    /**
     * Retourne l'état des feux d'une intersection à feux donnée.
     */
    public String afficherFeuxIntersection(String codeIntersection) {
        Intersection inter = trouverIntersection(codeIntersection);
        if (inter == null) {
            return "Intersection introuvable : " + codeIntersection;
        }
        if (!(inter instanceof IntersectionFeux)) {
            return "L'intersection " + inter.getCode() + " n'est pas une intersection à feux.";
        }
        return ((IntersectionFeux) inter).afficherFeux();
    }

    /**
     * Retourne la liste des véhicules actuellement sur une route avec leur position et leur vitesse.
     */
    public String afficherVehiculesRoute(String codeRoute) {
        Route route = trouverRoute(codeRoute);
        if (route == null) {
            return "Route introuvable : " + codeRoute;
        }
        List<Vehicule> vehicules = route.getVehiculesEnRoute();
        if (vehicules.isEmpty()) {
            return "Aucun véhicule sur la route " + route.getCode() + ".";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Véhicules sur ").append(route.getCode()).append(" :\n");
        for (Vehicule v : vehicules) {
            sb.append(String.format(Locale.US,
                    "  - %s | position : %.1f m | vitesse : %.1f km/h\n",
                    v.getImmatriculation(), v.getPosition(), v.getVitesseReelle()));
        }
        return sb.toString();
    }
    
    
    
    
    
    /**
 * Retourne true si aucune route du quartier ne contient de véhicule.
 */
public boolean estVide() {
    for (Route route : routes) {
        if (!route.getVehiculesEnRoute().isEmpty()) {
            return false;
        }
    }
    return true;
}

/**
 * Étape (a) : fait avancer d'une seconde les feux de toutes les intersections à feux.
 */
public void actualiserFeux() {
    for (Intersection inter : intersections) {
        if (inter instanceof IntersectionFeux) {
            ((IntersectionFeux) inter).mettreAJourFeux();
        }
    }
}

/**
 * Étape (b) : fait entrer un véhicule au début de la première route de son itinéraire.
 */
public void faireEntrer(Vehicule v) {
    if (v != null && v.getRouteActuelle() != null) {
        v.getRouteActuelle().entrer(v);
    }
}

/**
 * Étape (c) : réinitialise le suivi de la seconde sur chaque route, déplace
 * tous les véhicules qui ne sont pas déjà en attente, enregistre leur passage
 * pour les contrôles, puis les place en file d'attente ou les sort du quartier.
 */
public void deplacerVehicules(int temps) {
    for (Route route : routes) {
        route.reinitialiserSuiviSeconde();
    }
    for (Route route : routes) {
        for (Vehicule v : route.getVehiculesEnRoute()) {
            if (route.getQueue().contains(v)) {
                continue;
            }
            v.deplacer(temps);
            route.enregistrerCirculation(v);
            if (v.estAuBout()) {
                if (v.estSurDerniereRoute()) {
                    route.retirerVehicule(v);
                } else {
                    route.addQueue(v);
                }
            }
        }
    }
}

/**
 * Étape (d) : applique les règles de traversée sur toutes les intersections.
 */
public void faireTraverser(int temps) {
    for (Intersection inter : intersections) {
        inter.traiterTraversees(temps);
    }
}
}