package Items;

import Interfaces.InterfaceTakable;
import Interfaces.InterfaceWords;
import Rooms.Room;

public class Armor implements InterfaceTakable
{
    private static boolean takenStatus;
    public Armor(Room tent, InterfaceWords w)
    {
        takenStatus = false;
        tent.getIncludedItems().add(getStringItem());
        w.addWord(getStringItem());
    }

    @Override
    public boolean isTaken()
    {
        return getTakenStatus();
    }

    @Override
    public String getTakableStringItem()
    {
        return "armor";
    }

    @Override
    public void setTakenStatus(boolean s)
    {
        Armor.takenStatus = s;
    }
    @Override
    public void printTakenOK()
    {
        System.out.printf("\nYou have added a full body Armor to your bag. \n");
    }
    @Override
    public String getBagStringItem()
    {
        return "Full body armor";
    }

    @Override
    public boolean isWeapon() {
        return false;
    }

    @Override
    public boolean isKey() {
        return false;
    }

    //-------------Static--------------

    public static boolean getTakenStatus()
    {
        return takenStatus;
    }

    public static String getStringItem()
    {
        return "armor";
    }
}

