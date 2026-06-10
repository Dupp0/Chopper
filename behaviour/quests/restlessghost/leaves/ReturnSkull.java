package behaviour.quests.restlessghost.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.Client;
import org.lostclient.api.accessors.GameObjects;
import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.events.InventoryEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.tabs.Tab;
import org.lostclient.api.wrappers.tabs.Tabs;
import org.lostclient.api.wrappers.walking.Walking;

public class ReturnSkull extends Leaf {
    @Override
    public boolean isValid() {
        return PlayerSettings.getConfig(107) == 4 && !Client.isInCutscene();
    }

    @Override
    public int onLoop() {

        if(!Tabs.isOpen(Tab.INVENTORY)) {
            Tabs.open(Tab.INVENTORY);
            return ReactionGenerator.getNormal();
        }

        if(new InventoryEvent(Inventory.get(ItemID.GHOSTS_SKULL), "Use").on(GameObjects.closest(obj -> obj.hasName("Coffin") && !obj.hasAction("Open") && obj.canReachSurrounding())).executed()) {
            MethodProvider.sleepUntil(() -> Client.isInCutscene(), 5000);
            return ReactionGenerator.getNormal();
        }

        if(new EntityInteractEvent(GameObjects.closest(obj -> obj.hasName("Coffin") && obj.hasAction("Open") && obj.canReachSurrounding()), "Open").executed()) {
            MethodProvider.sleepUntil(() -> GameObjects.closest(obj -> obj.hasName("Coffin") && !obj.hasAction("Open")) != null, 5000);
            return ReactionGenerator.getNormal();
        }

        Walking.walk(new Tile(3248, 3193, 0));
        return ReactionGenerator.getNormal();
    }
}
