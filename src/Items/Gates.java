package Items;

import Interfaces.InterfaceOpenable;
import Interfaces.InterfaceWords;
import Rooms.Room;

public class Gates implements InterfaceOpenable
{
    private static boolean openStatus;

    public Gates(Room wooden_Horse, InterfaceWords w)
    {
        openStatus = false;
        wooden_Horse.getIncludedItems().add(getStringItem());
        w.addWord(getStringItem());
    }

    @Override
    public boolean isOpened()
    {
        return getOpenStatus();
    }

    @Override
    public void printOpenOk()
    {
        System.out.printf("\nYour comrades can enter the walls now.\n",getStringItem());
    }

    @Override
    public String getOpenableStringItem()
    {
        return "gates";
    }

    @Override
    public void setOpenStatus(boolean s) {

        openStatus = s;

    }

    //Static
    public static boolean getOpenStatus()
    {
        return openStatus;
    }

    public static String getStringItem()
    {
        return "Gates";
    }

}
