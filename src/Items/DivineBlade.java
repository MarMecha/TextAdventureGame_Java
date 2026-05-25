package Items;

import Interfaces.InterfaceTakable;
import Interfaces.InterfaceWords;
import Rooms.Room;

public class DivineBlade implements InterfaceTakable {
    private static boolean takenStatus;
    public DivineBlade(Room priam_hideout, InterfaceWords w)
    {
        takenStatus = false;
        priam_hideout.getIncludedItems().add(getStringItem());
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
        return "blade";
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
        DivineBlade.takenStatus = s;
    }
    @Override
    public void printTakenOK()
    {
        System.out.printf("\nYou have added a unique blade to your bag. \n");
    }
    @Override
    public String getBagStringItem()
    {
        return "Divine blade";
    }

    //-------------Static--------------

    public static boolean getTakenStatus()
    {
        return takenStatus;
    }

    public static String getStringItem()
    {
        return "blade";
    }
}
