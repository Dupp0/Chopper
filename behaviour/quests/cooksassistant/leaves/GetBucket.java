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

public class GetBucket extends Leaf {
    @Override
    public boolean isValid() {
        return !Inventory.contains(ItemID.BUCKET) && !Inventory.contains(ItemID.BUCKET_OF_MILK);
    }

    @Override
    public int onLoop() {
        if(new EntityInteractEvent(GroundItems.closest(item -> item.hasName("Bucket") && item.canReachSurrounding()), "Take").executed()) {
            MethodProvider.sleepUntil(() -> Inventory.contains("Bucket"), 5000);
            return ReactionGenerator.getNormal();
        }
        Walking.walk(new Tile(3216, 9624, 0));
        return ReactionGenerator.getNormal();
    }
}
