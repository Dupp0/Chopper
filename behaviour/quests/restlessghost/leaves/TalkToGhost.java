package behaviour.quests.restlessghost.leaves;

import org.lostclient.api.accessors.Dialogues;
import org.lostclient.api.accessors.GameObjects;
import org.lostclient.api.accessors.NPCs;
import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.walking.Walking;

public class TalkToGhost extends Leaf {
    @Override
    public boolean isValid() {
        return PlayerSettings.getConfig(107) == 2;
    }

    @Override
    public int onLoop() {

        if(Dialogues.inDialogue()) {
            Dialogues.solve("Yep, now tell me what the problem is.");
            return ReactionGenerator.getNormal();
        }

        if(new EntityInteractEvent(NPCs.closest(npc -> npc.hasName("Restless ghost") && npc.canReach()), "Talk-to").executed()) {
            MethodProvider.sleepUntil(() -> Dialogues.inDialogue(), 5000);
            return ReactionGenerator.getNormal();
        }

        if(new EntityInteractEvent(GameObjects.closest(obj -> obj.hasName("Coffin") && obj.canReachSurrounding()), "Open", "Search").executed()) {
            MethodProvider.sleepUntil(() -> NPCs.closest(npc -> npc.hasName("Restless ghost") && npc.canReach()) != null, 5000);
            return ReactionGenerator.getNormal();
        }

        Walking.walk(new Tile(3248, 3193, 0));
        return ReactionGenerator.getNormal();
    }
}
