package behaviour.quests.restlessghost.leaves;

import org.lostclient.api.accessors.Dialogues;
import org.lostclient.api.accessors.NPCs;
import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.walking.Walking;

public class TalkToUrhney extends Leaf {
    @Override
    public boolean isValid() {
        return PlayerSettings.getConfig(107) == 1;
    }

    @Override
    public int onLoop() {

        if(Dialogues.inDialogue()) {
            Dialogues.solve("Father Aereck sent me to talk to you.", "He's got a ghost haunting his graveyard.");
            return ReactionGenerator.getNormal();
        }

        if(new EntityInteractEvent(NPCs.closest(npc -> npc.hasName("Father Urhney") && npc.canReach()), "Talk-to").executed()) {
            MethodProvider.sleepUntil(() -> Dialogues.inDialogue(), 5000);
            return ReactionGenerator.getNormal();
        }

        Walking.walk(new Tile(3147, 3175, 0));
        return ReactionGenerator.getNormal();
    }
}
