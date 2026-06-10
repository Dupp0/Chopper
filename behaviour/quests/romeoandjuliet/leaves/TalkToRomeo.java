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


public class TalkToRomeo extends Leaf {
    @Override
    public boolean isValid() {
        return (PlayerSettings.getConfig(144) == 0 || PlayerSettings.getConfig(144) == 20 || PlayerSettings.getConfig(144) == 60) && !Client.isInCutscene();
    }

    @Override
    public int onLoop() {
        if (Dialogues.inDialogue()) {
            Dialogues.solve("Yes, I have seen her actually!", "Yes.", "Ok, thanks.");
            return ReactionGenerator.getNormal();
        }

        if (new EntityInteractEvent(NPCs.closest(npc -> npc.hasName("Romeo") && npc.canReach()), "Talk-to").executed()) {
            MethodProvider.sleepUntil(Dialogues::inDialogue, 5000);
            return ReactionGenerator.getNormal();
        }
        Walking.walk(new Tile(3211, 3423, 0));
        return ReactionGenerator.getNormal();
    }
}
