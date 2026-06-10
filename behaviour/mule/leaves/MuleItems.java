package behaviour.mule.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.events.muling.MuleRequestEvent;
import org.lostclient.api.events.muling.OfferedItem;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.utilities.container.OwnedItems;


public class MuleItems extends Leaf {
    @Override
    public boolean isValid() {
        return OwnedItems.count(ItemID.OAK_LOGS) > 0 || Inventory.contains(ItemID.OAK_LOGS + 1);
    }

    @Override
    public int onLoop() {
        if (new MuleRequestEvent()
                .addOfferedItem(new OfferedItem(ItemID.OAK_LOGS, OwnedItems.count(ItemID.OAK_LOGS)))
                .executed()) {
            return ReactionGenerator.getNormal();
        }
        return ReactionGenerator.getNormal();
    }
}
