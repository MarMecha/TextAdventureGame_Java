package Interactions;

import Interfaces.InterfaceKillable;
import Interfaces.InterfaceWords;
import Rooms.Room;

public class King implements InterfaceKillable {
    private static boolean killedStatus;
    public King(Room priam_hideout, InterfaceWords w)
    {
        killedStatus = false;
        priam_hideout.getIncludedChar().add(getStringChar());
        w.addWord(getStringChar());

    }

    @Override
    public boolean hasKilled()
    {
        return getKilledStatus();
    }

    @Override
    public void getKilledStatus(boolean b)
    {
        killedStatus = b;
    }

    @Override
    public void printKilled(){
        System.out.println("\nThe king is Dead.");
    }
    @Override
    public String getKIllableStringChar()
    {
        return "King";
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

    public static boolean getKilledStatus()
    {
        return killedStatus;
    }

    private String getStringChar()
    {
        return "king";
    }
}