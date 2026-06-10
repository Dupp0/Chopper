package behaviour.quests.sheepshearer;

import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.frameworks.tree.Branch;

public class SheepShearer extends Branch {
    @Override
    public boolean isValid() {
        return PlayerSettings.getConfig(179) != 21;
    }
}
