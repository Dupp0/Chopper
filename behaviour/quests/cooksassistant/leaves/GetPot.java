package behaviour.quests.cooksassistant.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.accessors.GroundItems;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.walking.Walking;

public class GetPot extends Leaf {
    @Override
    public boolean isValid() {
        return !Inventory.contains(ItemID.POT) && !Inventory.contains(ItemID.POT_OF_FLOUR);
    }

    @Override
    public int onLoop() {
        if(new EntityInteractEvent(GroundItems.closest(item -> item.hasName("Pot") && item.canReachSurrounding()), "Take").executed()) {
            MethodProvider.sleepUntil(() -> Inventory.contains("Pot"), 5000);
            return ReactionGenerator.getNormal();
        }
        Walking.walk(new Tile(3209, 3213, 0));
        return ReactionGenerator.getNormal();
    }
}
