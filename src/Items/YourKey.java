package Items;

import Interfaces.InterfaceTakable;
import Interfaces.InterfaceWords;

public class YourKey implements InterfaceTakable
{
    private static boolean takenStatus;

    public YourKey(InterfaceWords w)
    {

    }

    @Override
    public boolean isTaken()
    {
        return takenStatus;
    }

    @Override
    public String getTakableStringItem()
    {
        return "Key";
    }
    @Override
    public void setTakenStatus(boolean s)
    {
        YourKey.takenStatus = s;
    }
    @Override
    public void printTakenOK()
    {
        System.out.printf("\nYou have added %s in your bag. \n",getBagStringItem());
    }
    @Override
    public String getBagStringItem()
    {
        return "Loot box Key";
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

}
