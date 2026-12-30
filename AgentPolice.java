/** @author Cami */
public abstract class AgentPolice {
    private int matricule;
    private String nom;

    public AgentPolice(int matricule, String nom) {
        this.matricule = matricule;
        this.nom = nom;
    }

    public int getMatricule() { return matricule; }
    public String getNom() { return nom; }
}