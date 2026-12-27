
/**
 * Write a description of class RueUrbaine here.
 *
 * @author (Anfel )

 */
public class RueUrbaine extends Route 
{
    private boolean fermeeAuxPoidsLourds;
    
    public RueUrbaine(String code, String nom,
                      int longueur, int vitesseLimite,
                      Intersection debut, Intersection fin,
                      boolean fermeeAuxPoidsLourds) {

        super(code, nom, longueur, vitesseLimite, debut, fin);

        this.fermeeAuxPoidsLourds = fermeeAuxPoidsLourds;
    } 

    public boolean isFermeeAuxPoidsLourds() {
        return fermeeAuxPoidsLourds;
    }

     @Override
public boolean estAutorisee(Vehicule v) {
    return !(fermeeAuxPoidsLourds && v.estPoidsLourd());   // une urgence n'est pas un poids lourd
}
}