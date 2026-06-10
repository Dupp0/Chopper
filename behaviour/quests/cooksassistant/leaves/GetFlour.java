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

public class GetFlour extends Leaf {
    @Override
    public boolean isValid() {
        return !Inventory.contains(ItemID.POT_OF_FLOUR);
    }

    @Override
    public int onLoop() {
        if(PlayerSettings.getBitValue(5325) == 0) {
            if(Inventory.contains(ItemID.GRAIN) && !grainInHopper) {
                if (new EntityInteractEvent(GameObjects.closest(obj -> obj.hasName("Hopper") && obj.canReachSurrounding()), "Fill").executed()) {
                    MethodProvider.sleepUntil(() -> !Inventory.contains(ItemID.GRAIN), 5000);
                    grainInHopper = true;
                    return ReactionGenerator.getNormal();
                }
            }
            if(new EntityInteractEvent(GameObjects.closest(obj -> obj.hasName("Hopper controls") && obj.canReachSurrounding()), "Operate").executed()) {
                MethodProvider.sleepUntil(() -> PlayerSettings.getBitValue(5325) == 1, 5000);
                return ReactionGenerator.getNormal();
            }
            Walking.walk(new Tile(3165, 3307, 2));
            return ReactionGenerator.getNormal();
        }
        if(new EntityInteractEvent(GameObjects.closest(obj -> obj.hasName("Flour bin") && obj.canReachSurrounding()), "Empty").executed()) {
            MethodProvider.sleepUntil(() -> Inventory.contains(ItemID.POT_OF_FLOUR), 5000);
            grainInHopper = false;
            return ReactionGenerator.getNormal();
        }
        Walking.walk(new Tile(3166, 3305, 0));
        return ReactionGenerator.getNormal();
    }
}
