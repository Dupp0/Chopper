package behaviour.woodcutting.trees;

import data.Locations;
import org.lostclient.api.accessors.Skills;
import org.lostclient.api.frameworks.tree.Branch;
import org.lostclient.api.utilities.math.Calculations;
import org.lostclient.api.wrappers.map.Area;
import org.lostclient.api.wrappers.skill.Skill;

import java.util.ArrayList;

public class TreeBranch extends Branch {

    static ArrayList<Area> randomArea = new ArrayList<>(){{
        add(Locations.VARROCK_WEST_TREE_AREA);
        add(Locations.VARROCK_EAST_TREE_AREA);
        add(Locations.PORT_SARIM_TREE_AREA);
    }};

    public static Area TREE_AREA = randomArea.get(Calculations.random(randomArea.size() - 1));

    @Override
    public boolean isValid() {
        return Skills.getRealLevel(Skill.WOODCUTTING) < 15;
    }
}
