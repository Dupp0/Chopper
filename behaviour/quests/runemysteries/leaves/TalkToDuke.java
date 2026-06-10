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

public class TalkToDuke extends Leaf {
    @Override
    public boolean isValid() {
        return PlayerSettings.getConfig(63) == 0;
    }

    @Override
    public int onLoop() {

        if(Dialogues.inDialogue()) {
            Dialogues.solve("Talk about something else.", "Have you any quests for me?", "Yes.");
            return ReactionGenerator.getNormal();
        }

        if(new EntityInteractEvent(NPCs.closest(npc -> npc.hasName("Duke Horacio") && npc.canReach()), "Talk-to").executed()) {
            MethodProvider.sleepUntil(() -> Dialogues.inDialogue(), 5000);
            return ReactionGenerator.getNormal();
        }

        Walking.walk(new Tile(3209, 3222, 1));
        return ReactionGenerator.getNormal();
    }
}
