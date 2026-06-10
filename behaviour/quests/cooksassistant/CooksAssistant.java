package behaviour.quests.cooksassistant;

import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.frameworks.tree.Branch;

public class CooksAssistant extends Branch {

    public static boolean grainInHopper = false;

    @Override
    public boolean isValid() {
        return PlayerSettings.getConfig(29) != 2;
        //return !Quest.COOKS_ASSISTANT.isFinished();
    }
}
