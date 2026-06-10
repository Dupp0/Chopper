package behaviour.quests;

import data.API;
import net.runelite.api.VarPlayer;
import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.frameworks.tree.Branch;

public class QuestBranch extends Branch {
    @Override
    public boolean isValid(){
        if(PlayerSettings.getConfig(VarPlayer.QUEST_POINTS) >= 10) {
            API.tree.getBranches().remove(this);
            return false;
        }
        return true;
    }
}
