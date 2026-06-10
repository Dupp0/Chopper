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

public class SecondSpot extends Leaf {
    @Override
    public boolean isValid() {
        return Inventory.contains(ItemID.TREASURE_SCROLL_23068);
    }

    @Override
    public int onLoop() {
        if(Players.localPlayer().getTile().distance(new Tile(3203, 3212, 0)) == 0) {
            if(new InventoryEvent(Inventory.get("Spade"), "Dig").executed()){
                MethodProvider.sleepUntil(() -> Inventory.contains(ItemID.MYSTERIOUS_ORB_23069), 5000);
                return ReactionGenerator.getNormal();
            }
        }
        Walking.walkExact(new Tile(3203, 3212, 0));
        return ReactionGenerator.getNormal();
    }
}
