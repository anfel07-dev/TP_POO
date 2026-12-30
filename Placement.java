
import java.util.ArrayList;

/** @author Cami */
public class Placement {
    private ArrayList<UniteControle> unites;

    public Placement() {
        unites = new ArrayList<UniteControle>();
    }

    public void ajouterAgent(AgentControle agent) {
        unites.add(agent);
    }

    public void ajouterRadar(Radar radar) {
        unites.add(radar);
    }

    public void ajouterCamera(CameraFeuRouge camera) throws PlacementInvalideException {
        if (camera.getFeu() == null) {
            throw new PlacementInvalideException(camera.getDescription() + " : pas de feux");
        }
        unites.add(camera);
    }

    public ArrayList<UniteControle> getUnites() { return unites; }
}

