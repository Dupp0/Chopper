package behaviour.quests.xmarksthespot.leaves;

import net.runelite.api.ItemID;
import org.lostclient.api.accessors.NPCs;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.containers.bank.Bank;
import org.lostclient.api.events.EntityInteractEvent;
import org.lostclient.api.events.bank.withdraw.WithdrawEvent;
import org.lostclient.api.events.shop.ShopBuyEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.wrappers.map.Tile;
import org.lostclient.api.wrappers.shop.Shop;
import org.lostclient.api.wrappers.walking.Walking;

public class BuySpade extends Leaf {
    @Override
    public boolean isValid() {
        return !Inventory.contains(ItemID.SPADE);
    }

    @Override
    public int onLoop() {
        if(Inventory.count(ItemID.COINS_995) < 10) {
            if (Bank.openClosest()) {
                if (new WithdrawEvent(ItemID.COINS_995, 10).executed()) {
                    return ReactionGenerator.getNormal();
                }
            }
            return ReactionGenerator.getNormal();
        }

        if(Shop.isOpen()) {
            if(new ShopBuyEvent(ItemID.SPADE, Shop.Quantity.ONE).executed()) {
                MethodProvider.sleepUntil(() -> Inventory.contains(ItemID.SPADE), 5000);
                return ReactionGenerator.getNormal();
            }
        }

        if(new EntityInteractEvent(NPCs.closest(npc -> npc.hasID(2813, 2814) && npc.canReach()), "Trade").executed()) {
            MethodProvider.sleepUntil(Shop::isOpen, 5000);
            return ReactionGenerator.getNormal();
        }
        Walking.walk(new Tile(3212, 3246, 0));
        return ReactionGenerator.getNormal();

    }
}
