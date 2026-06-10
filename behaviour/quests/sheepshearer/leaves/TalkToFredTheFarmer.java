package behaviour.quests.sheepshearer.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.accessors.Dialogues;
import org.lostclient.api.accessors.NPCs;
import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.walking.Walking;

public class TalkToFredTheFarmer extends Leaf {
    @Override
    public boolean isValid() {
        return PlayerSettings.getConfig(179) == 0 || (PlayerSettings.getConfig(179) == 1 && Inventory.count(ItemID.BALL_OF_WOOL) >= 20);
    }

    @Override
    public int onLoop() {

        if(Dialogues.inDialogue()) {
            Dialogues.solve("I'm looking for a quest.", "Yes.", "I need to talk to you about shearing these sheep!");
            return ReactionGenerator.getNormal();
        }

        if(new EntityInteractEvent(NPCs.closest(npc -> npc.hasName("Fred the Farmer") && npc.canReach()), "Talk-to").executed()) {
            MethodProvider.sleepUntil(() -> Dialogues.inDialogue(), 5000);
            return ReactionGenerator.getNormal();
        }

        Walking.walk(new Tile(3189, 3273, 0));
        return ReactionGenerator.getNormal();
    }
}
