package behaviour.quests.restlessghost.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.containers.equipment.Equipment;
import org.lostclient.api.events.InventoryEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.tabs.Tab;
import org.lostclient.api.wrappers.tabs.Tabs;

public class EquipAmulet extends Leaf {
    @Override
    public boolean isValid() {
        return !Equipment.contains(ItemID.GHOSTSPEAK_AMULET) && Inventory.contains(ItemID.GHOSTSPEAK_AMULET);
    }

    @Override
    public int onLoop() {

        if(!Tabs.isOpen(Tab.INVENTORY)) {
            Tabs.open(Tab.INVENTORY);
            return ReactionGenerator.getNormal();
        }

        if(new InventoryEvent(Inventory.get(ItemID.GHOSTSPEAK_AMULET), "Wear").executed()) {
            MethodProvider.sleepUntil(() -> Equipment.contains(ItemID.GHOSTSPEAK_AMULET), 5000);
        }
        return ReactionGenerator.getNormal();
    }
}
