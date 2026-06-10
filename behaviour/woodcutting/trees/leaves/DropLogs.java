package behaviour.woodcutting.trees.leaves;

import org.lostclient.api.containers.Inventory;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.tabs.Tab;
import org.lostclient.api.wrappers.tabs.Tabs;

public class DropLogs extends Leaf {
    @Override
    public boolean isValid() {
        return Inventory.isFull();
    }

    @Override
    public int onLoop() {
        if(!Tabs.isOpen(Tab.INVENTORY)) {
            Tabs.open(Tab.INVENTORY);
            return ReactionGenerator.getNormal();
        }

        if(Inventory.dropAll(item -> !item.containsName(("axe")))) {
            return ReactionGenerator.getNormal();
        }

        return ReactionGenerator.getNormal();
    }
}
