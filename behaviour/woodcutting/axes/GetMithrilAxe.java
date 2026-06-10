package behaviour.woodcutting.axes;

import net.runelite.api.ItemID;
import org.lostclient.api.accessors.Skills;
import org.lostclient.api.containers.Inventory;
import org.lostclient.api.containers.bank.BankLocation;
import org.lostclient.api.events.loadout.InventoryLoadout;
import org.lostclient.api.events.loadout.WithdrawLoadoutEvent;
import org.lostclient.api.events.muling.MuleRequestEvent;
import org.lostclient.api.events.muling.RequiredItem;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.utilities.container.OwnedItems;
import org.lostclient.api.wrappers.skill.Skill;


public class GetMithrilAxe extends Leaf {

    InventoryLoadout loadout = new InventoryLoadout()
            .addReq(ItemID.MITHRIL_AXE, 1);

    @Override
    public boolean isValid() {
        return Skills.getRealLevel(Skill.WOODCUTTING) >= 21 && Skills.getRealLevel(Skill.WOODCUTTING) < 41 && !Inventory.contains("Mithril axe");
    }

    @Override
    public int onLoop() {
        if (!new WithdrawLoadoutEvent(loadout)
                .setBank(BankLocation.GRAND_EXCHANGE)
                .setBuyRemainder(true)
                .executed()) {
            int requiredCoins = (int) (loadout.getTotalPrice() * 1.2);
            int ownedCoins = OwnedItems.count(ItemID.COINS_995);

            if (ownedCoins < requiredCoins) {
                int coinsToMule = requiredCoins - ownedCoins;
                if (!new MuleRequestEvent()
                        .addRequiredItem(new RequiredItem(ItemID.COINS_995, coinsToMule))
                        .executed()) {
                    return ReactionGenerator.getNormal();
                }
            }
        }
        return ReactionGenerator.getNormal();
    }
}
