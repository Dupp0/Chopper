package behaviour;

import data.API;
import org.lostclient.api.Client;
import org.lostclient.api.accessors.Players;
import org.lostclient.api.accessors.Skills;
import org.lostclient.api.frameworks.tree.Leaf;
import org.lostclient.api.utilities.ReactionGenerator;
import org.lostclient.api.utilities.discord.DiscordWebhook;
import org.lostclient.api.wrappers.skill.Skill;

import java.io.IOException;

public class StuckAlert extends Leaf {

    private long startTime = System.currentTimeMillis() / 1000L;

    @Override
    public boolean isValid() {
        if(Skills.getRealLevel(Skill.WOODCUTTING) > 1) {
            API.tree.getBranches().remove(this);
            return false;
        }
        return (startTime + 4500) < (System.currentTimeMillis() / 1000L);
    }

    @Override
    public int onLoop() {
        DiscordWebhook webhook = new DiscordWebhook("");
        webhook.setUsername("Duppo bot");
        webhook.addEmbed(new DiscordWebhook.EmbedObject()
                .setTitle("---------------- BOT STUCK ----------------")
                .addField("Name: ", Players.localPlayer().getName(), true)
                .addField("PID: ", String.valueOf(Client.getProcessorPid()), true)
        );
        try {
            webhook.execute();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        API.tree.getBranches().remove(this);
        return ReactionGenerator.getNormal();
    }
}
