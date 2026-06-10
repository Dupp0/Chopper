package behaviour.woodcutting.axes;

import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.containers.bank.Bank;
import org.lostclient.api.containers.bank.BankLocation;
import org.lostclient.api.containers.equipment.Equipment;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;

public class DepositEquipment extends Leaf {
    @Override
    public boolean isValid() {
        return !Equipment.isEmpty();
    }

    @Override
    public int onLoop() {
        if(Bank.traverseOpen(BankLocation.GRAND_EXCHANGE)) {
            Bank.depositEquipment();
            MethodProvider.sleepUntil(() -> Equipment.isEmpty(), 5000);
        }
        return ReactionGenerator.getNormal();
    }
}
