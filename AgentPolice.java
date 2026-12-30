/**
 * Classe abstraite représentant un policier (matricule et nom).
 *
 * @author Anfel
 */
public abstract class AgentPolice {
    private int  matricule;
    private String nom;

    public AgentPolice(int matricule, String nom) {
    if (matricule <= 0) {
        throw new IllegalArgumentException("Le matricule doit être strictement positif.");
    }
    if (nom == null || nom.trim().isEmpty()) {
        throw new IllegalArgumentException("Le nom de l'agent ne peut pas être vide.");
    }
    this.matricule = matricule;
    this.nom = nom;
}

    public int  getMatricule() {
        return matricule;
    }

    public String getNom() {
        return nom;
    }

    @Override
    public String toString() {
        return nom + " (matricule " + matricule + ")";
    }
}