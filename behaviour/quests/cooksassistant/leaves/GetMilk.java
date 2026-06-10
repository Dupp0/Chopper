package behaviour.quests.cooksassistant.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.accessors.GameObjects;
import org.lostclient.api.accessors.Players;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.walking.Walking;

public class GetMilk extends Leaf {
    @Override
    public boolean isValid() {
        return Inventory.contains(ItemID.BUCKET);
    }

    @Override
    public int onLoop() {
        if(new EntityInteractEvent(GameObjects.closest(obj -> obj.hasName("Dairy cow") && obj.canReachSurrounding()), "Milk").executed()) {
            MethodProvider.sleepUntil(() -> Inventory.contains(ItemID.BUCKET_OF_MILK) && !Players.localPlayer().isAnimating(), 15000);
            return ReactionGenerator.getNormal();
        }
        Walking.walk(new Tile(3171, 3317, 0));
        return ReactionGenerator.getNormal();
    }
}
