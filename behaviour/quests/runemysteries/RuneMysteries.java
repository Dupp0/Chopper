package behaviour.quests.runemysteries;

import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.frameworks.tree.Branch;

public class RuneMysteries extends Branch {
    @Override
    public boolean isValid() {
        return PlayerSettings.getConfig(63) != 6;
    }
}
