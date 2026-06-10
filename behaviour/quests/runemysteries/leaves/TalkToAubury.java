package behaviour.quests.runemysteries.leaves;

import org.lostclient.api.accessors.Dialogues;
import org.lostclient.api.accessors.NPCs;
import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.accessors.Players;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.walking.Walking;

public class TalkToAubury extends Leaf {
    @Override
    public boolean isValid() {
        return PlayerSettings.getConfig(63) == 3 ||PlayerSettings.getConfig(63) == 4;
    }

    @Override
    public int onLoop() {

        if(Dialogues.inDialogue()) {
            Dialogues.solve("I've been sent here with a package for you.", "Anything useful in that package I gave you?");
            return ReactionGenerator.getNormal();
        }

        if(!Players.localPlayer().isInCombat() && new EntityInteractEvent(NPCs.closest(npc -> npc.hasName("Aubury") && npc.canReach()), "Talk-to").executed()) {
            MethodProvider.sleepUntil(() -> Dialogues.inDialogue(), 5000);
            return ReactionGenerator.getNormal();
        }

        Walking.walk(new Tile(3252, 3401, 0));
        return ReactionGenerator.getNormal();
    }
}
