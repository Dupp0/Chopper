package behaviour;

import org.lostclient.api.accessors.Widgets;
import org.lostclient.api.accessors.Worlds;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.events.InventoryEvent;
import org.lostclient.api.events.WidgetEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.ReactionGenerator;

public class ClaimXPLamp extends Leaf {

    @Override
    public boolean isValid() {
        return Inventory.contains("Antique lamp");
    }

    @Override
    public int onLoop() {


        if (Widgets.getWidgetChild(240, 26) == null) {
            new InventoryEvent(Inventory.get("Antique lamp"), "Rub")
                    .setEventCompleteCondition(() -> Widgets.getWidget(240) != null && Widgets.getWidget(240).isOpen())
                    .executed();
            return ReactionGenerator.getNormal();
        }
        if (Worlds.getMyWorld().isMember()) {
            if (Widgets.getWidgetChild(240, 26, 0) != null && !Widgets.getWidgetChild(240, 26, 0).getText().contains("Agility")) {
                new WidgetEvent(Widgets.getWidgetChild(240, x -> x.hasAction("Agility")), "Agility")
                        .setEventCompleteCondition(() -> Widgets.getWidgetChild(240, 26, 0).getText().contains("Agility"))
                        .setEventTimeout(5000)
                        .executed();
                return ReactionGenerator.getNormal();
            }
            new WidgetEvent(Widgets.getWidgetChild(240, 26), "Confirm")
                    .setEventCompleteCondition(() -> !Inventory.contains("Antique lamp"))
                    .setEventTimeout(5000)
                    .executed();
            return ReactionGenerator.getNormal();
        } else {
            if (Widgets.getWidgetChild(240, 26, 0) != null && !Widgets.getWidgetChild(240, 26, 0).getText().contains("Magic")) {
                new WidgetEvent(Widgets.getWidgetChild(240, x -> x.hasAction("Magic")), "Magic")
                        .setEventCompleteCondition(() -> Widgets.getWidgetChild(240, 26, 0).getText().contains("Magic"))
                        .setEventTimeout(5000)
                        .executed();
                return ReactionGenerator.getNormal();
            }
            new WidgetEvent(Widgets.getWidgetChild(240, 26), "Confirm")
                    .setEventCompleteCondition(() -> !Inventory.contains("Antique lamp"))
                    .setEventTimeout(5000)
                    .executed();
        }

        return ReactionGenerator.getNormal();
    }
}
