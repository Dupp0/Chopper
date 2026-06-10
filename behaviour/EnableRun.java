package behaviour;

import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.utilities.math.Calculations;
import org.lostclient.api.wrappers.walking.Walking;

public class EnableRun extends Leaf {
    @Override
    public boolean isValid() {
        return Walking.getRunEnergy() > Calculations.random(30, 35) && !Walking.isRunEnabled();
    }

    @Override
    public int onLoop() {
        MethodProvider.log(String.valueOf(Walking.getRunEnergy()));
        if(Walking.toggleRun()) {
            MethodProvider.sleepUntil(Walking::isRunEnabled, 5000);
        }
        return ReactionGenerator.getNormal();
    }
}
