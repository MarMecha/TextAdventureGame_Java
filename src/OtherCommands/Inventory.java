package OtherCommands;

import Interfaces.InterfaceTakable;

import java.util.ArrayList;
import java.util.List;

public class Inventory
{
    private static List<InterfaceTakable> bag = new ArrayList<>();

    public static List<InterfaceTakable> getBag()
    {
        return bag;
    }
}
