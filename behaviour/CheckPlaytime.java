package behaviour;

import data.API;
import net.runelite.api.widgets.WidgetInfo;
import org.lostclient.api.Client;
import org.lostclient.api.accessors.Dialogues;
import org.lostclient.api.accessors.Widgets;
import org.lostclient.api.containers.bank.Bank;
import org.lostclient.api.events.DialogueEvent;
import org.lostclient.api.events.WidgetEvent;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.AccountSettings;
import org.lostclient.api.utilities.Log;
import org.lostclient.api.utilities.MethodProvider;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.utilities.math.Calculations;
import org.lostclient.api.wrappers.input.Keyboard;
import org.lostclient.api.wrappers.tabs.Tab;
import org.lostclient.api.wrappers.tabs.Tabs;
import org.lostclient.api.wrappers.widgets.WidgetChild;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class CheckPlaytime extends Leaf
{
    public static Instant unrestrictTime;

    @Override
    public boolean isValid()
    {
        if (!AccountSettings.getBooleanValue("Has 20 hrs")) {
            return !Client.hasMembership() && (unrestrictTime == null || unrestrictTime.isBefore(Instant.now()));
        }
        API.tree.getBranches().remove(this);
        return false;
    }

    @Override
    public int onLoop()
    {
        Log.info("Checking playtime...");

        if (Bank.isOpen())
        {
            Bank.close();
            return ReactionGenerator.getPredictable();
        }

        if (Dialogues.inDialogue())
        {
            if (Dialogues.canContinue())
            {
                Log.info("Continuing dialog...");
                Keyboard.type(" ", false);
                return ReactionGenerator.getNormal();
            }

            if (!new DialogueEvent("Yes and don't ask me again").executed())
            {
                Log.severe("Failed to execute dialog event!");
                return ReactionGenerator.getNormal();
            }
        }

        if (!Tabs.isOpen(Tab.QUEST))
        {
            Log.info("Open quest tab...");
            openTab(Tab.QUEST);
            return ReactionGenerator.getNormal();
        }

        WidgetChild playedTime = Widgets.getWidgetChild(712, 2, 100);
        if (playedTime == null || playedTime.getText() == null)
        {
            Log.severe("Failed to find play time widget!");

            WidgetChild characterSummary = Widgets.getWidgetChild(WidgetInfo.QUESTTAB_QUEST_TAB.getGroupId(), widgetChild -> widgetChild.hasAction("Character Summary"));
            if (characterSummary != null)
            {
                Log.info("Interacting with character summary widget...");
                if (new WidgetEvent(characterSummary, "Character Summary").executed())
                {
                    MethodProvider.sleepUntil(() -> Widgets.getWidgetChild(712, 2, 100) != null, 2_500);
                }
            }

            return Calculations.random(2000, 3000);
        }

        if (!playedTime.isVisible())
        {
            WidgetChild characterSummary = Widgets.getWidgetChild(629, 3);
            if (characterSummary == null)
            {
                Log.severe("Failed to find character summary widget!");
                return Calculations.random(2000, 3000);
            }

            if (!characterSummary.interact())
            {
                Log.severe("Failed to click character summary widget!");
                return Calculations.random(2000, 3000);
            }

            return Calculations.random(2000, 3000);
        }

        String text = playedTime.getText();

        if (text.contains("Click to reveal"))
        {
            Log.info("Clicking on the play time to reveal");

            WidgetChild revealButton = Widgets.getWidgetChild(712, 3, 7);
            if (revealButton == null)
            {
                Log.severe("Failed to find reveal button widget!");
                return Calculations.random(2000, 3000);
            }

            if (!new WidgetEvent(revealButton, "Reveal").executed())
            {
                Log.severe("Failed to interact with reveal button widget!");
                return Calculations.random(2000, 3000);
            }

            return Calculations.random(1000, 1500);
        }
        if (playedTime != null) {
            String currentAgeString = playedTime.getText().replace("Time Played: <col=0dc10d>", "").replace("</col>", "").trim();
            String[] ageParts = currentAgeString.split(",");
            int currentMinutes = 0;
            for (String s : ageParts) {
                if (s.contains("hour"))
                    currentMinutes += getNbr(s) * 60;
                if (s.contains("day"))
                    currentMinutes += getNbr(s) * 60 * 24;
                if (s.contains("minute"))
                    currentMinutes += getNbr(s);
            }
            /*we dont have 20 hrs, calculate time shit and set timer*/
            /*todo: current minutes = account age in minutes determined by currentAgeString*/
            /*todo: figure out determining minutes remaining before unrestrict*/
            int minutesRemaining = 1200 - currentMinutes;
            if (currentMinutes >= 1200 || (minutesRemaining < 0)) {
                AccountSettings.setBooleanValue("Has 20 hrs", true);
                return ReactionGenerator.getLowPredictable();
            }


            Log.info("Current minutes: " + currentMinutes);
            Log.info("Remaining minutes: " + minutesRemaining);
            if (new WidgetEvent(Widgets.getWidgetChild(712, 3, 7),"Hide").executed())
                unrestrictTime = Instant.now().plus(minutesRemaining + 5, ChronoUnit.MINUTES);

        }
        return ReactionGenerator.getNormal();
    }
    private WidgetChild playtimeWidget(){
        return Widgets.getWidgetChild(712, w -> w.getText().contains("Time played"));
    }
    private boolean openTab(Tab tab)
    {
        if (Tabs.isOpen(tab)) return true;

        WidgetChild widgetChild = tab.getWidget();
        Log.info("Tab widget: " + widgetChild);
        if (widgetChild != null && widgetChild.isVisible())
        {
            for (String action : widgetChild.getActions())
            {
                return widgetChild.interact(action);
            }
        }

        return false;
    }
    private int getNbr(String str) {
        // Strip string of anything which is not a number
        str = str.replaceAll("[^\\d]", "");
        return Integer.parseInt(str);
    }
}
