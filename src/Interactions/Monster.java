package Interactions;
import Interfaces.InterfaceKillable;
import Interfaces.InterfaceWords;
import Rooms.Room;

public class Monster implements InterfaceKillable
{
    private static boolean killStatus;

    public Monster(Room cave, InterfaceWords w)
    {
        killStatus=false;
        cave.getIncludedChar().add(getStringChar());
        w.addWord(getStringChar());
    }

    @Override
    public boolean hasKilled()
    {
        return getKilledStatus();
    }

    @Override
    public void getKilledStatus(boolean s)
    {
        killStatus = s;
    }


    @Override
    public String getKIllableStringChar()
    {
        return "Monster";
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
    public boolean isCharacter() {
        return true;
    }

    @Override
    public void printKilled() {
    }

    public static boolean getKilledStatus()
    {
        return killStatus;
    }

    public static String getStringChar()
    {
        return "Monster";
    }


}