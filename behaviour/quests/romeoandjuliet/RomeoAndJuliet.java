package behaviour.quests.romeoandjuliet;

import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.frameworks.tree.Branch;

public class RomeoAndJuliet extends Branch {
    @Override
    public boolean isValid() {
        return PlayerSettings.getConfig(144) != 100;
        //return !Quest.ROMEO__JULIET.isFinished();
    }
}
