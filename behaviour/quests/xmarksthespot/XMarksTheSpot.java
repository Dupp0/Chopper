package behaviour.quests.xmarksthespot;

import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.frameworks.tree.Branch;

public class XMarksTheSpot extends Branch {
    @Override
    public boolean isValid() {
        return PlayerSettings.getBitValue(8063) != 8;
        //return !Quest.X_MARKS_THE_SPOT.isFinished();
    }
}
