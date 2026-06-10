package behaviour.woodcutting.oaks.leaves;

import org.lostclient.api.accessors.Players;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.walking.Walking;

import static behaviour.woodcutting.oaks.OakBranch.OAK_AREA;

public class WalkToOaks extends Leaf {
    @Override
    public boolean isValid() {
        return !Inventory.isFull() && !OAK_AREA.contains(Players.localPlayer());
    }

    @Override
    public int onLoop() {
        Walking.walk(OAK_AREA.getRandomTile());
        return ReactionGenerator.getNormal();
    }
}
