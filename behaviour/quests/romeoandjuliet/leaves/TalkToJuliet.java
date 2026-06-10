package behaviour.quests.romeoandjuliet.leaves;

import org.lostclient.api.Client;
import org.lostclient.api.accessors.Dialogues;
import org.lostclient.api.accessors.NPCs;
import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.walking.Walking;


public class TalkToJuliet extends Leaf {
    @Override
    public boolean isValid() {
        return (PlayerSettings.getConfig(144) == 10 || PlayerSettings.getConfig(144) == 50) && !Client.isInCutscene();
    }

    @Override
    public int onLoop() {
        if(Dialogues.inDialogue()) {
            Dialogues.solve();
            return ReactionGenerator.getNormal();
        }

        if(new EntityInteractEvent(NPCs.closest(npc -> npc.hasName("Juliet") && npc.canReach()), "Talk-to").executed()) {
            MethodProvider.sleepUntil(Dialogues::inDialogue, 5000);
            return ReactionGenerator.getNormal();
        }
        Walking.walk(new Tile(3158, 3426, 1));
        return ReactionGenerator.getNormal();
    }
}
