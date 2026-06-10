package behaviour.woodcutting.oaks.leaves;

import org.lostclient.api.containers.Inventory;
import org.lostclient.api.containers.bank.Bank;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.ReactionGenerator;

import static behaviour.woodcutting.oaks.OakBranch.randomAreaInt;


public class BankOaks extends Leaf {
    @Override
    public boolean isValid() {
        return Inventory.isFull() && randomAreaInt < 3;
    }

    @Override
    public int onLoop() {
        if (Bank.openClosest()) {
            if (Bank.depositAllExcept(item -> item.containsName("axe"))) {
                return ReactionGenerator.getNormal();
            }
        }
        return ReactionGenerator.getNormal();
    }
}
