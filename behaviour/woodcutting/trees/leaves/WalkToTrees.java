package behaviour.woodcutting.trees.leaves;

import org.lostclient.api.accessors.Players;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.walking.Walking;

import static behaviour.woodcutting.trees.TreeBranch.TREE_AREA;

public class WalkToTrees extends Leaf {
    @Override
    public boolean isValid() {
        return !Inventory.isFull() && !TREE_AREA.contains(Players.localPlayer());
    }

    @Override
    public int onLoop() {
        Walking.walk(TREE_AREA.getRandomTile());
        return ReactionGenerator.getNormal();
    }
}
