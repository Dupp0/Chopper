package behaviour.woodcutting.trees.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.accessors.Dialogues;
import org.lostclient.api.accessors.GameObjects;
import org.lostclient.api.accessors.Players;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.walking.Walking;

import static behaviour.woodcutting.trees.TreeBranch.TREE_AREA;


public class ChopTrees extends Leaf {
    @Override
    public boolean isValid() {
        return !Inventory.isFull()
                && TREE_AREA.contains(Players.localPlayer())
                && !Players.localPlayer().isAnimating()
                && !Players.localPlayer().isMoving();
    }

    @Override
    public int onLoop() {
        if(new EntityInteractEvent(GameObjects.closest(obj -> obj.getName().equals("Tree") && obj.hasAction("Chop down")), "Chop down").executed()) {
            MethodProvider.sleepUntil(() -> Players.localPlayer().isAnimating() || Dialogues.canContinue(), 5000);
        }
        return ReactionGenerator.getNormal();
    }
}
