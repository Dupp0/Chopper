package behaviour.quests.xmarksthespot.leaves;

import org.lostclient.api.accessors.Dialogues;
import org.lostclient.api.accessors.NPCs;
import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.walking.Walking;

public class TalkToVeos extends Leaf {
    @Override
    public boolean isValid() {
        return PlayerSettings.getBitValue(8063) == 0;
        //return Quest.X_MARKS_THE_SPOT.isNotStarted();
    }

    @Override
    public int onLoop() {

        if(Dialogues.inDialogue()) {
            Dialogues.solve("I'm looking for a quest.", "Yes.");
            return ReactionGenerator.getNormal();
        }

        if(new EntityInteractEvent(NPCs.closest(npc -> npc.hasName("Veos") && npc.canReach()), "Talk-to").executed()) {
            MethodProvider.sleepUntil(Dialogues::inDialogue, 5000);
            return ReactionGenerator.getNormal();
        }
        Walking.walk(new Tile(3228, 3241, 0));
        return ReactionGenerator.getNormal();
    }
}
