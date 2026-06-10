package behaviour.quests.sheepshearer.leaves;

import net.runelite.api.ItemID;
import org.apache.commons.math3.stat.descriptive.summary.Product;
import org.lostclient.api.accessors.GameObjects;
import org.lostclient.api.accessors.PlayerSettings;
import org.lostclient.api.accessors.Players;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.processing.Production;
import org.lostclient.api.wrappers.walking.Walking;

public class SpinBalls extends Leaf {

    private long lastAction = 0;

    @Override
    public boolean isValid() {
        if(Players.localPlayer().getAnimation() == 894) {
            lastAction = System.currentTimeMillis();
        }
        return PlayerSettings.getConfig(179) == 1 && Inventory.contains(ItemID.WOOL) && !isSpinning();
    }

    @Override
    public int onLoop() {

        if(Production.isOpen()) {
            Production.interact("Ball of Wool");
            MethodProvider.sleepUntil(() -> Players.localPlayer().isAnimating(), 5000);
            return ReactionGenerator.getNormal();
        }

        if(new EntityInteractEvent(GameObjects.closest(obj -> obj.hasName("Spinning wheel") && obj.canReachSurrounding()), "Spin").executed()) {
            MethodProvider.sleepUntil(() -> Production.isOpen(), 5000);
            return ReactionGenerator.getNormal();
        }

        Walking.walk(new Tile(3209, 3214, 1));
        return ReactionGenerator.getNormal();
    }

    private boolean isSpinning () {
        return System.currentTimeMillis() - lastAction < 3000;
    }
}
