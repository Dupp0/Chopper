package behaviour.woodcutting.oaks;

import data.Locations;
import org.lostclient.api.accessors.Skills;
import org.lostclient.api.frameworks.tree.Branch;
import org.lostclient.api.utilities.math.Calculations;
import org.lostclient.api.wrappers.map.Area;
import org.lostclient.api.wrappers.skill.Skill;

import java.util.ArrayList;

public class OakBranch extends Branch {

    static ArrayList<Area> randomArea = new ArrayList<>(){{
        add(Locations.VARROCK_EAST_OAK_AREA1);
        add(Locations.VARROCK_EAST_OAK_AREA2);
        add(Locations.VARROCK_WEST_OAK_AREA);
        add(Locations.PORT_SARIM_AREA1);
        add(Locations.PORT_SARIM_AREA2);
    }};

    public static int randomAreaInt = Calculations.random(randomArea.size() - 1);
    public static Area OAK_AREA = randomArea.get(randomAreaInt);

    @Override
    public boolean isValid() {
        return Skills.getRealLevel(Skill.WOODCUTTING) >= 15;
    }
}
