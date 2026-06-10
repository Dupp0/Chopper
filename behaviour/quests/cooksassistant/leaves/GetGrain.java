package behaviour.quests.cooksassistant.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.accessors.GameObjects;
import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.walking.Walking;

import static behaviour.quests.cooksassistant.CooksAssistant.grainInHopper;

public class GetGrain extends Leaf {
    @Override
    public boolean isValid() {
        return !Inventory.contains(ItemID.GRAIN) && PlayerSettings.getBitValue(5325) == 0 && !Inventory.contains(ItemID.POT_OF_FLOUR) && !grainInHopper;
    }

    @Override
    public int onLoop() {
        if(new EntityInteractEvent(GameObjects.closest(obj -> obj.hasName("Wheat") && obj.canReach()), "Pick").executed()) {
            MethodProvider.sleepUntil(() -> Inventory.contains(ItemID.GRAIN), 5000);
            return ReactionGenerator.getNormal();
        }
        Walking.walk(new Tile(3161, 3293, 0));
        return ReactionGenerator.getNormal();
    }
}
