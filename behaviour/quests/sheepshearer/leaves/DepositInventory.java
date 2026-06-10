package behaviour.quests.sheepshearer.leaves;

import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.containers.bank.Bank;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;

public class DepositInventory extends Leaf {
    @Override
    public boolean isValid() {
        return PlayerSettings.getConfig(179) == 0 && Inventory.emptySlotCount() < 21;
    }

    @Override
    public int onLoop() {
        if(Bank.openClosest()) {
            Bank.depositInventory();
            MethodProvider.sleepUntil(() -> Inventory.isEmpty(), 5000);
        }
        return ReactionGenerator.getNormal();
    }
}
