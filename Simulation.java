import java.util.ArrayList;
import java.util.Locale;

/** @author Cami */
public class Simulation {
    private Quartier quartier;
    private Scenario scenario;
    private Placement placement;
    private RegistreInfractions registre;

    public Simulation(Quartier quartier, Scenario scenario, Placement placement) {
        this.quartier = quartier;
        this.scenario = scenario;
        this.placement = placement;
        this.registre = new RegistreInfractions();
    }

    public void lancer() {
        ArrayList<Vehicule> vehicules = scenario.getVehicules();
        int temps = 0;
        int suivant = 0; // prochain vehicule a faire partir
        while (suivant < vehicules.size() || !quartier.estVide()) {
            temps++;
            quartier.actualiserFeux();                      // a
            if (suivant < vehicules.size()) {               // b
                quartier.faireEntrer(vehicules.get(suivant));
                suivant++;
            }
            quartier.deplacerVehicules(temps);              // c
            quartier.faireTraverser(temps);                 // d
            for (UniteControle u : placement.getUnites()) { // e
                u.detecter(temps, registre);
            }
        }
        registre.retirerUrgences();
        afficherResultats();
    }

    public ArrayList<Infraction> nonSignalees() {
        ArrayList<Infraction> resultat = new ArrayList<Infraction>();
        for (Vehicule v : scenario.getVehicules()) {
            for (Infraction i : v.getInfractionsCommises()) {
                if (!registre.contient(v, i.getRoute(), i.getType())) {
                    resultat.add(i);
                }
            }
        }
        return resultat;
    }

    public int nombreCommises() {
        int nombre = 0;
        for (Vehicule v : scenario.getVehicules()) {
            nombre = nombre + v.getInfractionsCommises().size();
        }
        return nombre;
    }

    public double tauxDetection() {
        if (nombreCommises() == 0) {
            return 0; // pour ne pas diviser par zero
        }
        int signalees = nombreCommises() - nonSignalees().size();
        return (double) signalees / nombreCommises();
    }

    public void afficherResultats() {
        System.out.println("=== REGISTER ===");
        registre.afficher();
        System.out.println("=== OFFENCES PER TYPE ===");
        System.out.println("SPEEDING: " + registre.parType(TypeInfraction.SPEEDING).size()
                + " | RED_LIGHT: " + registre.parType(TypeInfraction.RED_LIGHT).size()
                + " | PROHIBITED_ROAD: " + registre.parType(TypeInfraction.PROHIBITED_ROAD).size());
        System.out.println("=== COMMITTED OFFENCES NOT REPORTED ===");
        for (Infraction i : nonSignalees()) {
            System.out.println(i.getVehicule().getImmatriculation() + " | "
                    + i.getRoute().getCode() + " | " + i.getType());
        }
        System.out.println("=== DETECTION RATE ===");
        int signalees = nombreCommises() - nonSignalees().size();
        System.out.println(signalees + "/" + nombreCommises() + " = "
                + String.format(Locale.US, "%.2f", tauxDetection()));
    }

    public RegistreInfractions getRegistre() { return registre; }
}