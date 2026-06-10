
import behaviour.*;
import behaviour.mule.MuleBranch;
import behaviour.mule.leaves.DepositInventory;
import behaviour.mule.leaves.MuleItems;
import behaviour.mule.leaves.Stop;
import behaviour.quests.QuestBranch;
import behaviour.quests.cooksassistant.CooksAssistant;
import behaviour.quests.cooksassistant.leaves.*;
import behaviour.quests.restlessghost.RestlessGhost;
import behaviour.quests.restlessghost.leaves.*;
import behaviour.quests.romeoandjuliet.RomeoAndJuliet;
import behaviour.quests.romeoandjuliet.leaves.*;
import behaviour.quests.runemysteries.RuneMysteries;
import behaviour.quests.runemysteries.leaves.TalkToArchmage;
import behaviour.quests.runemysteries.leaves.TalkToAubury;
import behaviour.quests.runemysteries.leaves.TalkToDuke;
import behaviour.quests.sheepshearer.SheepShearer;
import behaviour.quests.sheepshearer.leaves.ShearSheep;
import behaviour.quests.sheepshearer.leaves.SpinBalls;
import behaviour.quests.sheepshearer.leaves.TalkToFredTheFarmer;
import behaviour.quests.xmarksthespot.XMarksTheSpot;
import behaviour.quests.xmarksthespot.leaves.*;
import behaviour.fallback.FallbackLeaf;
import behaviour.woodcutting.WoodcuttingBranch;
import behaviour.woodcutting.axes.DepositEquipment;
import behaviour.woodcutting.axes.GetBronzeAxe;
import behaviour.woodcutting.axes.GetMithrilAxe;
import behaviour.woodcutting.axes.GetRuneAxe;
import behaviour.woodcutting.oaks.OakBranch;
import behaviour.woodcutting.oaks.leaves.BankOaks;
import behaviour.woodcutting.oaks.leaves.ChopOaks;
import behaviour.woodcutting.oaks.leaves.DepositOaks;
import behaviour.woodcutting.oaks.leaves.WalkToOaks;
import behaviour.woodcutting.trees.TreeBranch;
import behaviour.woodcutting.trees.leaves.ChopTrees;
import behaviour.woodcutting.trees.leaves.DropLogs;
import behaviour.woodcutting.trees.leaves.WalkToTrees;
import data.API;
import org.lostclient.api.Client;
import org.lostclient.api.accessors.Skills;
import org.lostclient.api.events.random.RandomManager;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.frameworks.tree.Tree;
import org.lostclient.api.listeners.Painter;
import org.lostclient.api.script.AbstractScript;
import org.lostclient.api.script.ScriptManifest;
import org.lostclient.api.utilities.paint.CustomPaint;
import org.lostclient.api.utilities.paint.PaintInfo;
import org.lostclient.api.wrappers.skill.Skill;
import org.lostclient.api.wrappers.walking.Walking;
import org.lostclient.api.wrappers.walking.dax.DaxWalker;
import org.lostclient.api.wrappers.walking.dax.Server;

import java.awt.*;
import java.time.Instant;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;


@ScriptManifest(author = "Duppo", name = "Oak suicide legacy", version = 1.1)
public class Main extends AbstractScript implements Painter, PaintInfo {

    private final CustomPaint CUSTOM_PAINT = new CustomPaint(this,
            CustomPaint.PaintLocations.BOTTOM_LEFT_PLAY_SCREEN, new Color[]{new Color(255, 251, 255)},
            "Trebuchet MS",
            new Color[]{new Color(50, 50, 50, 175)},
            new Color[]{new Color(28, 28, 29)},
            1, false, 5, 3, 0);


    @Override
    public int onLoop() {
        return API.tree.onLoop();
    }


    @Override
    public void onStart(String[] args) {
        Server server = new Server(", "");
        Walking.setDaxWalker(new DaxWalker(server));

        Client.setRebootOnCrash(true);
        RandomManager.setAutoLoginEnabled(false);
        RandomManager.setHandleDeathsOffice(true);
        Client.setExitOnBan(true);

        ArrayList<Leaf> quests = new ArrayList<>(){{
            add(new RomeoAndJuliet().addLeafs(
                    new GetCadavaBerries(), new TalkToRomeo(), new TalkToJuliet(), new TalkToFatherLawrence(), new TalkToApothecary()
            ));
            add(new CooksAssistant().addLeafs(
                    new GetBucket(), new GetPot(), new GetEgg(), new GetMilk(), new GetGrain(),  new GetFlour(), new TalkToCook()
            ));
            add(new XMarksTheSpot().addLeafs(
                    new BuySpade(), new TalkToVeos(), new FirstSpot(), new SecondSpot(), new ThirdSpot(), new FourthSpot(), new FinishQuest()
            ));
            add(new RuneMysteries().addLeafs(
                    new TalkToDuke(), new TalkToArchmage(), new TalkToAubury()
            ));
            add(new SheepShearer().addLeafs(
                    new behaviour.quests.sheepshearer.leaves.DepositInventory(), new TalkToFredTheFarmer(), new ShearSheep(), new SpinBalls()
            ));
            add(new RestlessGhost().addLeafs(
                    new TalkToAereck(), new TalkToUrhney(), new EquipAmulet(), new TalkToGhost(), new GetSkull(), new ReturnSkull()
            ));
        }};
        Collections.shuffle(quests);

        API.tree.addBranches(
                new Login(),
                new ContinueDialog(),
                new CheckPlaytime(),
                new StuckAlert(),
                new EnableRun(),
                new ClaimXPLamp(),
                new MuleBranch().addLeafs(
                        new DepositInventory(), new MuleItems(), new Stop()
                ),
                new QuestBranch().addLeafs(
                        quests.get(0),
                        quests.get(1),
                        quests.get(2),
                        quests.get(3),
                        quests.get(4),
                        quests.get(5)
                ),
                new WoodcuttingBranch().addLeafs(
                        new DepositEquipment(), new GetBronzeAxe(), new GetMithrilAxe(), new GetRuneAxe(),
                        new TreeBranch().addLeafs(
                                new WalkToTrees(), new ChopTrees(), new DropLogs()
                        ),
                        new OakBranch().addLeafs(
                                new WalkToOaks(), new ChopOaks(), new BankOaks(), new DepositOaks()
                        )
                ),
                //FALLBACK
                new FallbackLeaf()
        );

    }

    @Override
    public void onPaint(Graphics2D graphics2D) {
        CUSTOM_PAINT.paint(graphics2D);
    }

    @Override
    public String[] getPaintInfo() {
        String unrestricted;
        if(CheckPlaytime.unrestrictTime == null) {
            unrestricted = "00:00:00";
        } else {
            unrestricted = LocalTime.ofSecondOfDay(Instant.now().until(CheckPlaytime.unrestrictTime, ChronoUnit.SECONDS)).toString();
        }
        return new String[]{
                AbstractScript.getScriptName() + " V" + AbstractScript.getScriptVersion(),
                "Runetime: " + CUSTOM_PAINT.getRuntimeString(),
                "Time to unrestricted: " + unrestricted,
                "Current Branch: " + Tree.currentBranch,
                "Current Leaf: " + Tree.currentLeaf,
                "WC Level: " + Skills.getRealLevel(Skill.WOODCUTTING),
                "TTL: " + Skills.getTotalLevel()
        };
    }
}

