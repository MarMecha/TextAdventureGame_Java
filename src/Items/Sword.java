package Items;

import Interfaces.InterfaceTakable;
import Interfaces.InterfaceWords;
import Rooms.Room;

public class Sword implements InterfaceTakable
{
    private static boolean takenStatus;
    public Sword(Room tent, InterfaceWords w)
    {
        takenStatus = false;
        tent.getIncludedItems().add(getStringItem());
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
        return "Sword";
    }

    @Override
    public boolean isWeapon()
    {
        return true;
    }
    @Override
    public boolean isKey()
    {
        return false;
    }



    @Override
    public void setTakenStatus(boolean s)
    {
        Sword.takenStatus = s;
    }
    @Override
    public void printTakenOK()
    {
        System.out.printf("\nYou have added sword to your bag. \n");
    }
    @Override
    public String getBagStringItem()
    {
        return "Long Sword";
    }

    //-------------Static--------------

    public static boolean getTakenStatus()
    {
        return takenStatus;
    }

    public static String getStringItem()
    {
        return "Sword";
    }
}


