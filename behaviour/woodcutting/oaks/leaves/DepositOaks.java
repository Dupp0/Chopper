package behaviour.woodcutting.oaks.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.accessors.Dialogues;
import org.lostclient.api.accessors.GameObjects;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.events.InventoryEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.tabs.Tab;
import org.lostclient.api.wrappers.tabs.Tabs;
import org.lostclient.api.wrappers.walking.Walking;

import static behaviour.woodcutting.oaks.OakBranch.randomAreaInt;

public class DepositOaks extends Leaf {
    @Override
    public boolean isValid() {
        return Inventory.isFull() && randomAreaInt >= 3;
    }

    @Override
    public int onLoop() {

        if(!Tabs.isOpen(Tab.INVENTORY)) {
            Tabs.open(Tab.INVENTORY);
            return ReactionGenerator.getNormal();
        }

        if(Dialogues.inDialogue()) {
            Dialogues.solve("All");
            MethodProvider.sleepUntil(() -> !Inventory.contains(ItemID.OAK_LOGS), 3000);
            return ReactionGenerator.getNormal();
        }

        if(new InventoryEvent("Oak logs", "Use").on(GameObjects.closest(obj -> obj != null && obj.getName().equals("Bank deposit box") &&  obj.containsAction("Deposit") && obj.canReachSurrounding())).executed()) {
            MethodProvider.sleepUntil(Dialogues::inDialogue, 10000);
            return ReactionGenerator.getNormal();
        }
        Walking.walk(new Tile(3045, 3235, 0));
        return ReactionGenerator.getNormal();
    }
}
