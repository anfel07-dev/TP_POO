/** @author Anfel
   */
public abstract class Policier {
    private int matricule;   // ex. 1001
    private String nom;      // ex. "Saidi"

    // Appelé par : super(...) dans AgentCirculation et AgentControle
    public Policier(int matricule, String nom) {
        this.matricule = matricule;
        this.nom = nom;
    }

    // Utilisées pour afficher l'auteur d'une infraction
    // (partie du binôme)
    public int getMatricule() { return matricule; }
    public String getNom() { return nom; }
}