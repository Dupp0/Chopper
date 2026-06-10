package behaviour.fallback;

import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.ReactionGenerator;

public class FallbackLeaf extends Leaf {
    @Override
    public boolean isValid() {
        return true;
    }

    @Override
    public int onLoop() {
        return ReactionGenerator.getNormal();
    }
}
