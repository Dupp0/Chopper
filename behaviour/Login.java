package behaviour;

import org.lostclient.api.Client;
import org.lostclient.api.events.random.events.LoginEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;

public class Login extends Leaf {
    @Override
    public boolean isValid() {
        return !Client.isLoggedIn();
    }

    @Override
    public int onLoop() {
        if (new LoginEvent(Client.getLoginUsername(), Client.getLoginPassword()).setRandomWorld(world -> !world.isLeagues() && !world.isMember() && !world.isPvp() && !world.isTargetWorld() && !world.isTournamentWorld() && world.getMinLevel() < 500).executed())
        {
            MethodProvider.sleepUntil(Client::isLoggedIn, 30000);
        }
        return ReactionGenerator.getNormal();
    }
}
