import java.util.ArrayList;

/** @author Cami */
public class RegistreInfractions {
    private ArrayList<Infraction> infractions;

    public RegistreInfractions() {
        infractions = new ArrayList<Infraction>();
    }

    public void ajouter(Infraction infraction) {
        infractions.add(infraction);
    }

    public ArrayList<Infraction> parVehicule(Vehicule v) {
        ArrayList<Infraction> resultat = new ArrayList<Infraction>();
        for (Infraction i : infractions) {
            if (i.getVehicule() == v) {
                resultat.add(i);
            }
        }
        return resultat;
    }

    public ArrayList<Infraction> parType(TypeInfraction type) {
        ArrayList<Infraction> resultat = new ArrayList<Infraction>();
        for (Infraction i : infractions) {
            if (i.getType() == type) {
                resultat.add(i);
            }
        }
        return resultat;
    }

    public int compterPar(UniteControle unite) {
        int nombre = 0;
        for (Infraction i : infractions) {
            if (i.getUnite() == unite) {
                nombre++;
            }
        }
        return nombre;
    }

    public int taille() {
        return infractions.size();
    }

    public boolean contient(Vehicule v, Route route, TypeInfraction type) {
        for (Infraction i : infractions) {
            if (i.getVehicule() == v && i.getRoute() == route && i.getType() == type) {
                return true;
            }
        }
        return false;
    }

    public void retirerUrgences() {
        // on parcourt de la fin vers le debut pour ne sauter aucun element
        for (int k = infractions.size() - 1; k >= 0; k--) {
            if (infractions.get(k).getVehicule().estUrgence()) {
                infractions.remove(k);
            }
        }
    }

    public void afficher() {
        for (Infraction i : infractions) {
            System.out.println(i);
        }
    }
}