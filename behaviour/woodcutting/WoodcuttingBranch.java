package behaviour.woodcutting;

import org.lostclient.api.Client;
import org.lostclient.api.frameworks.tree.Branch;

public class WoodcuttingBranch extends Branch {
    @Override
    public boolean isValid() {
        return Client.isLoggedIn();
    }
}
