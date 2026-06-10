package behaviour.quests.xmarksthespot.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.accessors.Players;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.events.InventoryEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.walking.Walking;

public class FirstSpot extends Leaf {
    @Override
    public boolean isValid() {
        return Inventory.contains(ItemID.TREASURE_SCROLL);
    }

    @Override
    public int onLoop() {
        if(Players.localPlayer().getTile().distance(new Tile(3230, 3209, 0)) == 0) {
            if(new InventoryEvent(Inventory.get("Spade"), "Dig").executed()){
                MethodProvider.sleepUntil(() -> Inventory.contains(ItemID.TREASURE_SCROLL_23068), 5000);
                return ReactionGenerator.getNormal();
            }
        }
        Walking.walkExact(new Tile(3230, 3209, 0));
        return ReactionGenerator.getNormal();
    }
}
