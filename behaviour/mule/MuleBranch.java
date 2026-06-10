package behaviour.mule;

import net.runelite.api.VarPlayer;
import org.lostclient.api.Client;
import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.accessors.Skills;
import org.lostclient.api.frameworks.tree.Branch;
import org.lostclient.api.utilities.AccountSettings;

public class MuleBranch extends Branch {

    @Override
    public boolean isValid() {
        return Client.isLoggedIn() && AccountSettings.getBooleanValue("Has 20 hrs") && Skills.getTotalLevel() >= 100 && PlayerSettings.getConfig(VarPlayer.QUEST_POINTS) >= 10;
    }
}
