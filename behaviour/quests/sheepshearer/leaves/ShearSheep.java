package behaviour.quests.sheepshearer.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.accessors.NPCs;
import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.walking.Walking;

public class ShearSheep extends Leaf {
    @Override
    public boolean isValid() {
        return PlayerSettings.getConfig(179) == 1 && !Inventory.contains(ItemID.BALL_OF_WOOL) && Inventory.count(ItemID.WOOL) < 20;
    }

    @Override
    public int onLoop() {
        int woolCount = Inventory.count(ItemID.WOOL);
        if(new EntityInteractEvent(NPCs.closest(npc -> npc.hasName("Sheep") && npc.hasAction("Shear") && !npc.hasAction("Talk-to") && npc.canReach()), "Shear").executed()) {
            MethodProvider.sleepUntil(() -> woolCount != Inventory.count(ItemID.WOOL), 5000);
            return ReactionGenerator.getNormal();
        }
        Walking.walk(new Tile(3202, 3266, 0));
        return ReactionGenerator.getNormal();
    }
}
