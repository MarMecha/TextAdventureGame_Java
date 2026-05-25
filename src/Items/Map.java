package Items;

import Interfaces.InterfaceTakable;
import Interfaces.InterfaceWords;
import Rooms.Room;

public class Map implements InterfaceTakable
{
    private static boolean takenStatus;
    public Map(Room cave, InterfaceWords w)
    {
        takenStatus = false;
        cave.getIncludedItems().add(getStringItem());
        w.addWord(getStringItem());
    }

    @Override
    public boolean isTaken()
    {
        return takenStatus;
    }

    @Override
    public String getTakableStringItem()
    {
        return "Map";
    }

    @Override
    public boolean isWeapon()
    {
        return false;
    }
    @Override
    public boolean isKey()
    {
        return false;
    }



    @Override
    public void setTakenStatus(boolean s)
    {
        Map.takenStatus = s;
    }
    @Override
    public void printTakenOK()
    {
        System.out.printf("\nYou have added map to your bag. \n");
    }
    @Override
    public String getBagStringItem()
    {
        return "Returning map";
    }

    //-------------Static--------------

    public static boolean getTakenStatus()
    {
        return takenStatus;
    }

    public static String getStringItem()
    {
        return "Map";
    }
}




