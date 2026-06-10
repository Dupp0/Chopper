package behaviour.quests.runemysteries.leaves;

import org.lostclient.api.accessors.Dialogues;
import org.lostclient.api.accessors.NPCs;
import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.walking.Walking;

public class TalkToArchmage extends Leaf {
    @Override
    public boolean isValid() {
        return PlayerSettings.getConfig(63) == 1 || PlayerSettings.getConfig(63) == 2 || PlayerSettings.getConfig(63) == 5;
    }

    @Override
    public int onLoop() {

        if(Dialogues.inDialogue()) {
            Dialogues.solve("Okay, here you are.", "Go ahead.", "Yes, certainly.");
            return ReactionGenerator.getNormal();
        }

        if(new EntityInteractEvent(NPCs.closest(npc -> npc.hasName("Archmage Sedridor") && npc.canReach()), "Talk-to").executed()) {
            MethodProvider.sleepUntil(() -> Dialogues.inDialogue(), 5000);
            return ReactionGenerator.getNormal();
        }

        Walking.walk(new Tile(3105, 9570, 0));
        return ReactionGenerator.getNormal();
    }
}
