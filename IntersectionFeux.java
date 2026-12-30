import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Représente une intersection régulée par deux feux de signalisation alternés.
 * Le premier feu est initialement VERT et le second ROUGE.
 *
 * @author Anfel
 */
public class IntersectionFeux extends Intersection {
    private FeuSignalisation feu1;
    private FeuSignalisation feu2;
    private Map<Route, FeuSignalisation> feuxParRoute;

    public IntersectionFeux(String code, String nom) {
        super(code, nom);
        this.feu1 = new FeuSignalisation(CouleurFeu.VERT);
        this.feu2 = new FeuSignalisation(CouleurFeu.ROUGE);
        this.feuxParRoute = new HashMap<>();
    }

    /**
     * Associe une route entrante au feu 1 ou au feu 2.
     */
    public void assignerFeu(Route route, int numeroFeu) {
        if (route == null) {
            throw new IllegalArgumentException("La route ne peut pas être nulle.");
        }
        if (!routesEntrantes.contains(route)) {
            throw new IllegalArgumentException(
                    "La route " + route.getCode() + " n'arrive pas à l'intersection " + getCode() + ".");
        }
        if (numeroFeu == 1) {
            feuxParRoute.put(route, feu1);
        } else if (numeroFeu == 2) {
            feuxParRoute.put(route, feu2);
        } else {
            throw new IllegalArgumentException("Le numéro de feu doit être 1 ou 2.");
        }
    }

    public FeuSignalisation getFeu1() {
        return feu1;
    }

    public FeuSignalisation getFeu2() {
        return feu2;
    }

    public FeuSignalisation getFeuPourRoute(Route route) {
        return feuxParRoute.get(route);
    }

    /**
 * Fait avancer les deux feux d'une seconde (étape a de la simulation).
 */
public void mettreAJourFeux() {
    feu1.mettreAJourCouleur();
    feu2.mettreAJourCouleur();
}

    

    @Override
    public void reinitialiser() {
        feu1.reinitialiser();
        feu2.reinitialiser();
    }

    /**
     * Examine chaque route entrante dans l'ordre d'ajout au quartier :
     * laisse passer la tête de file si le feu est VERT, si c'est un véhicule
     * d'urgence ou s'il grille les feux rouges.
     */
    @Override
    public List<Vehicule> traiterTraversees(int temps) {
        List<Vehicule> traverses = new ArrayList<>();

        for (Route route : routesEntrantes) {
            Vehicule premier = route.premierEnAttente();
            if (premier == null) {
                continue;
            }

            FeuSignalisation feu = feuxParRoute.get(route);
            if (feu == null) {
                throw new IllegalStateException(
                        "Aucun feu n'est assigné à la route " + route.getCode() + ".");
            }

            boolean autorise = feu.estVert() || premier.estUrgence() || premier.isGrilleFeux();
            if (autorise) {
                Vehicule traverse = faireTraverser(route);
                if (traverse != null) {
                    traverses.add(traverse);
                    if (feu.estRouge() && !traverse.estUrgence()) {
                        traverse.commettre(route, TypeInfraction.RED_LIGHT);
                    }
                }
            }
        }

        return traverses;
    }

    /**
     * Retourne une représentation textuelle de l'état des deux feux et de leurs routes.
     */
    public String afficherFeux() {
        StringBuilder routesFeu1 = new StringBuilder();
        StringBuilder routesFeu2 = new StringBuilder();

        for (Route r : routesEntrantes) {
            FeuSignalisation feu = feuxParRoute.get(r);
            if (feu == feu1) {
                if (routesFeu1.length() > 0) {
                    routesFeu1.append(", ");
                }
                routesFeu1.append(r.getCode());
            } else if (feu == feu2) {
                if (routesFeu2.length() > 0) {
                    routesFeu2.append(", ");
                }
                routesFeu2.append(r.getCode());
            }
        }

        return "Intersection " + getCode() + " (" + getNom() + ")\n"
                + "  Feu 1 : " + feu1 + " | routes : [" + routesFeu1 + "]\n"
                + "  Feu 2 : " + feu2 + " | routes : [" + routesFeu2 + "]";
    }
     @Override
public FeuSignalisation getFeu(Route route) {
    return feuxParRoute.get(route);
}
    @Override
    public String toString() {
        return super.toString() + " [à feux]";
    }
}