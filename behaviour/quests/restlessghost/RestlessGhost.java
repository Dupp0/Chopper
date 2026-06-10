package behaviour.quests.restlessghost;

import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.frameworks.tree.Branch;

public class RestlessGhost extends Branch {
    @Override
    public boolean isValid() {
        return PlayerSettings.getConfig(107) != 5;
    }
}
