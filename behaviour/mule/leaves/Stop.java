package behaviour.mule.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.Client;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.script.AbstractScript;
import org.lostclient.api.utilities.container.OwnedItems;

public class Stop extends Leaf {
    @Override
    public boolean isValid() {
        return OwnedItems.count(ItemID.OAK_LOGS) == 0 && !Inventory.contains(ItemID.OAK_LOGS + 1);
    }

    @Override
    public int onLoop() {
        AbstractScript.setStopped();
        System.exit(0);
        return 600;
    }
}
