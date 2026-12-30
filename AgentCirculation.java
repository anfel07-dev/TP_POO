import java.util.List;

/**
 * Représente un agent de circulation chargé de réguler une intersection.
 * Ne signale aucune infraction : il choisit à chaque seconde le véhicule
 * autorisé à traverser selon l'ordre d'arrivée en file d'attente.
 *
 * @author Anfel
 */
public class AgentCirculation extends AgentPolice {

    public AgentCirculation(int matricule, String nom) {
        super(matricule, nom);
    }

    /**
     * Sélectionne un seul véhicule non-urgent en tête de file parmi les routes entrantes :
     * - celui qui est arrivé le premier au bout de sa route (tempsArrivee minimal) ;
     * - en cas d'égalité, celui de la route examinée en premier (ordre d'ajout au quartier).
     * Retourne null si aucun véhicule non-urgent n'attend.
     */
    public Vehicule choisirVehiculeAutorise(List<Route> routesEntrantes) {
        if (routesEntrantes == null || routesEntrantes.isEmpty()) {
            return null;
        }

        Vehicule choisi = null;
        int meilleurTemps = Integer.MAX_VALUE;

        for (Route route : routesEntrantes) {
            Vehicule premier = route.premierEnAttente();
            if (premier == null || premier.estUrgence()) {
                continue;
            }

            int tempsArrivee = premier.getTempsArrivee();
            if (choisi == null || tempsArrivee < meilleurTemps) {
                choisi = premier;
                meilleurTemps = tempsArrivee;
            }
        }

        return choisi;
    }

    @Override
    public String toString() {
        return "Agent de circulation " + super.toString();
    }
}