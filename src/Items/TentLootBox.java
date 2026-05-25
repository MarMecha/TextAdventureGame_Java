package Items;

import Interfaces.InterfaceOpenable;
import Interfaces.InterfaceWords;
import Rooms.Room;

public class TentLootBox implements InterfaceOpenable
{
    private static boolean openStatus;

    public TentLootBox(Room tent, InterfaceWords w)
    {
        openStatus = false;
        tent.getIncludedItems().add(getStringItem());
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
        System.out.printf("\nYou opened the %s .\n",getStringItem());
        printSwordRevealed();
    }

    @Override
    public String getOpenableStringItem()
    {
        return "box";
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

    public static void printSwordRevealed()
    {
        System.out.println("\nYou found your sword!!!\n");
    }

    public static String getStringItem()
    {
        return "Box";
    }

}
