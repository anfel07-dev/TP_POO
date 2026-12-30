import java.util.ArrayList;

/** @author Cami, Anfel */
public class Main {
    public static void main(String[] args) throws TraficException {
        // ===== INTERSECTIONS =====
        IntersectionPriorite E1 = new IntersectionPriorite("E1", "Entree 1");
        IntersectionPriorite E2 = new IntersectionPriorite("E2", "Entree 2");
        IntersectionFeux L = new IntersectionFeux("L", "Feux");
        IntersectionPriorite P = new IntersectionPriorite("P", "Priorite");
        AgentCirculation saidi = new AgentCirculation(1001, "Saidi");
        IntersectionAgent O = new IntersectionAgent("O", "Agent", saidi);
        IntersectionPriorite X = new IntersectionPriorite("X", "Sortie");

        // ===== ROUTES (ordre : code, nom, debut, fin, longueur, vitesseLimite, ...) =====
        Route R1 = new RueUrbaine("R1", "R1", E1, L, 300, 50, false);
        Route R2 = new RueUrbaine("R2", "R2", E2, L, 300, 50, false);
        Route R3 = new TronconAutoroute("R3", "R3", L, P, 600, 90, 60);
        Route R4 = new RueUrbaine("R4", "R4", L, P, 210, 50, true);
        Route R5 = new RueUrbaine("R5", "R5", P, O, 300, 50, false);
        Route R7 = new RueUrbaine("R7", "R7", E2, O, 150, 50, false);
        Route R6 = new RueUrbaine("R6", "R6", O, X, 200, 50, false);

        // ===== QUARTIER =====
        Quartier quartier = new Quartier();
        quartier.ajouterIntersection(E1);
        quartier.ajouterIntersection(E2);
        quartier.ajouterIntersection(L);
        quartier.ajouterIntersection(P);
        quartier.ajouterIntersection(O);
        quartier.ajouterIntersection(X);

        quartier.ajouterRoute(R1);
        quartier.ajouterRoute(R2);
        quartier.ajouterRoute(R3);
        quartier.ajouterRoute(R4);
        quartier.ajouterRoute(R5);
        quartier.ajouterRoute(R7);
        quartier.ajouterRoute(R6);

        // ===== CONFIGURATION DES INTERSECTIONS (APRES ajouterRoute) =====
        L.assignerFeu(R1, 1);
        L.assignerFeu(R2, 2);
        P.setRoutePrincipale(R3);
        X.setRoutePrincipale(R6);

        // ===== SCENARIO =====
        ArrayList<Route> it1 = new ArrayList<Route>();
        it1.add(R1); it1.add(R3); it1.add(R5); it1.add(R6);
        ArrayList<Route> it2 = new ArrayList<Route>();
        it2.add(R2); it2.add(R4); it2.add(R5); it2.add(R6);
        ArrayList<Route> it4 = new ArrayList<Route>();
        it4.add(R7); it4.add(R6);

        Scenario scenario = new Scenario();
        scenario.ajouterVehicule(new VehiculePrive("V1", 150, 72, false, it1));
        scenario.ajouterVehicule(new VehiculeLourd("V2", 90, 54, true, it2));
        scenario.ajouterVehicule(new VehiculeUrgence("V3", 160, 90, false, it1));
        scenario.ajouterVehicule(new VehiculePrive("V4", 120, 36, false, it4));
        scenario.ajouterVehicule(new VehiculePrive("V5", 45, 45, false, it1));

        // ===== PLACEMENT A =====
        Placement placement = new Placement();
        placement.ajouterRadar(new Radar(R1, 155, 5));
        placement.ajouterAgent(new AgentControle(2001, "Benali", R4, 100));
        placement.ajouterCamera(new CameraFeuRouge(R2));

        new Simulation(quartier, scenario, placement).lancer();
    }
}