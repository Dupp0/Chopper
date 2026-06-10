package behaviour.quests.restlessghost.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.accessors.GameObjects;
import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.walking.Walking;

public class GetSkull extends Leaf {
    @Override
    public boolean isValid() {
        return PlayerSettings.getConfig(107) == 3;
    }

    @Override
    public int onLoop() {

        if(new EntityInteractEvent(GameObjects.closest(obj -> obj.hasID(2146) && obj.canReachSurrounding()), "Search").executed()) {
            MethodProvider.sleepUntil(() -> Inventory.contains(ItemID.GHOSTS_SKULL), 5000);
            return ReactionGenerator.getNormal();
        }

        Walking.walk(new Tile(3119, 9566, 0));
        return ReactionGenerator.getNormal();
    }
}
