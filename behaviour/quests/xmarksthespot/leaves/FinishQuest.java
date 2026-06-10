package behaviour.quests.xmarksthespot.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.accessors.Dialogues;
import org.lostclient.api.accessors.NPCs;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.walking.Walking;

public class FinishQuest extends Leaf {
    @Override
    public boolean isValid() {
        return Inventory.contains(ItemID.ANCIENT_CASKET);
    }

    @Override
    public int onLoop() {
        if(Dialogues.inDialogue()) {
            Dialogues.solve();
            return ReactionGenerator.getNormal();
        }

        if(new EntityInteractEvent(NPCs.closest(npc -> npc.hasName("Veos") && npc.canReach()), "Talk-to").executed()) {
            MethodProvider.sleepUntil(Dialogues::inDialogue, 5000);
            return ReactionGenerator.getNormal();
        }
        Walking.walk(new Tile(3054, 3246, 0));
        return ReactionGenerator.getNormal();
    }
}
