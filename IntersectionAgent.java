import java.util.ArrayList;
import java.util.List;

/**
 * Représente une intersection régulée par un agent de circulation.
 * Les véhicules d'urgence en tête de file traversent toujours ; parmi les
 * autres routes entrantes, l'agent autorise au plus un véhicule non-urgent
 * par seconde.
 *
 * @author Anfel
 */
public class IntersectionAgent extends Intersection {
    private AgentCirculation agent;

    public IntersectionAgent(String code, String nom, AgentCirculation agent) {
        super(code, nom);
        if (agent == null) {
            throw new IllegalArgumentException("L'agent de circulation ne peut pas être nul.");
        }
        this.agent = agent;
    }

    public AgentCirculation getAgent() {
        return agent;
    }

    public void setAgent(AgentCirculation agent) {
        if (agent == null) {
            throw new IllegalArgumentException("L'agent de circulation ne peut pas être nul.");
        }
        this.agent = agent;
    }

    /**
     * Applique la règle de passage de l'agent de circulation :
     * - les véhicules d'urgence en tête de file traversent toujours ;
     * - sur les routes n'ayant pas déjà laissé passer un véhicule durant cette seconde,
     *   l'agent autorise au plus un véhicule non-urgent (premier arrivé en file, puis
     *   ordre d'ajout de la route au quartier).
     */
    @Override
    public List<Vehicule> traiterTraversees(int temps) {
        List<Vehicule> traverses = new ArrayList<>();
        List<Route> routesDisponibles = new ArrayList<>();

        for (Route route : routesEntrantes) {
            Vehicule premier = route.premierEnAttente();
            if (premier != null && premier.estUrgence()) {
                Vehicule traverse = faireTraverser(route);
                if (traverse != null) {
                    traverses.add(traverse);
                }
            } else {
                routesDisponibles.add(route);
            }
        }

        Vehicule autorise = agent.choisirVehiculeAutorise(routesDisponibles);
        if (autorise != null) {
            for (Route route : routesDisponibles) {
                if (route.premierEnAttente() == autorise) {
                    Vehicule traverse = faireTraverser(route);
                    if (traverse != null) {
                        traverses.add(traverse);
                    }
                    break;
                }
            }
        }

        return traverses;
    }

    @Override
    public String toString() {
        return super.toString() + " [agent : " + agent.getNom()
                + ", matricule " + agent.getMatricule() + "]";
    }
}