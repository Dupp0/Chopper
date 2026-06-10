package behaviour;

import org.lostclient.api.accessors.Dialogues;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.ReactionGenerator;

public class ContinueDialog extends Leaf {
    @Override
    public boolean isValid() {
        return Dialogues.canContinue() || Dialogues.isProcessing();
    }

    @Override
    public int onLoop() {
        if(Dialogues.canContinue()) {
            if(Dialogues.continueDialogue()) {
                return ReactionGenerator.getNormal();
            }
        }
        return ReactionGenerator.getNormal();
    }
}
