package Interactions;

import Interfaces.InterfaceTalkable;
import Interfaces.InterfaceWords;
import Rooms.Room;

public class Guard implements InterfaceTalkable
{
    private static boolean talkedStatus;
    public Guard(Room wooden_Horse, InterfaceWords w)
    {
        talkedStatus = false;
        wooden_Horse.getIncludedChar().add(getStringChar());
        w.addWord(getStringChar());
    }

    @Override
    public boolean hasTalked()
    {
        return getTalkedStatus();
    }
    @Override
    public void getTalkedStatus(boolean b)
    {
        talkedStatus = b;
    }

    @Override
    public String getTalkableStringChar()
    {
        return "Guard";
    }

    @Override
    public void printTalked()
    {
        System.out.printf("\nGuard: \n");
    }


    @Override
    public boolean isWeapon() {
        return false;
    }

    @Override
    public boolean isKey() {
        return false;
    }
    @Override
    public boolean isCharacter()
    {
        return true;
    }

    //-------------Static--------------

    public static boolean getTalkedStatus()
    {
        return talkedStatus;
    }

    public static String getStringChar()
    {
        return "guard";
    }
}
