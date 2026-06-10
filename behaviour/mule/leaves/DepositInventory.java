package behaviour.mule.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.containers.bank.Bank;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.utilities.container.OwnedItems;

public class DepositInventory extends Leaf {
    @Override
    public boolean isValid() {
        return Inventory.contains(ItemID.RUNE_AXE) && !Inventory.contains(ItemID.OAK_LOGS + 1) || OwnedItems.count(ItemID.OAK_LOGS) == 0;
    }

    @Override
    public int onLoop() {

        if(!Bank.isOpen()) {
            Bank.openClosest();
            MethodProvider.sleepUntil(Bank::isOpen, 5000);
            return ReactionGenerator.getNormal();
        }

        if(Bank.isOpen()) {
            Bank.depositInventory();
            MethodProvider.sleepUntil(Inventory::isEmpty, 3000);
            return ReactionGenerator.getNormal();
        }

        return ReactionGenerator.getNormal();
    }
}
