package behaviour.quests.romeoandjuliet.leaves;

import data.Locations;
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


public class GetCadavaBerries extends Leaf {

    @Override
    public boolean isValid() {
        return !Inventory.contains(ItemID.CADAVA_BERRIES) && PlayerSettings.getConfig(144) == 0;
        //return !Inventory.contains(ItemID.CADAVA_BERRIES) && Quest.ROMEO__JULIET.isNotStarted();
    }

    @Override
    public int onLoop() {
        if (new EntityInteractEvent(GameObjects.closest(o -> o.hasID(23625, 23626) && o.canReachSurrounding()), "Pick-from").executed())
        {
            MethodProvider.sleepUntil(() -> Inventory.contains(ItemID.CADAVA_BERRIES), 5000);
            return ReactionGenerator.getNormal();
        }

        Walking.walk(new Tile(3273, 3371, 0));
        return ReactionGenerator.getNormal();
    }
}
