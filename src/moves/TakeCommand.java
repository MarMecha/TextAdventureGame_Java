package moves;

import Convo.Output;
import Interfaces.InterfaceTakable;
import Interfaces.InterfaceVerbsWithNoun;
import Interfaces.InterfaceWords;
import OtherCommands.ApplyCommands;
import OtherCommands.Initialization;
import OtherCommands.Inventory;

public class TakeCommand implements InterfaceVerbsWithNoun
{
    private static boolean itemFound1,itemFound2;

    public TakeCommand(InterfaceWords w)
    {
        w.addWord(getStringCommand());
    }

    @Override
    public void doCommand()
    {
        itemFound1 = false;
        itemFound2 = false;
        for (String x : Initialization.currentRoom.getIncludedItems())
        {
            if (x.toLowerCase().contains(ApplyCommands.getSecondCommand().toLowerCase()))
            {
                itemFound1=true;
                for (InterfaceTakable p : Initialization.getTakableItems())
                {
                    if ( p.getTakableStringItem().toLowerCase().contains(ApplyCommands.getSecondCommand().toLowerCase()) )
                    {
                        itemFound2 = true;

                            if (p.isTaken()==false)
                            {
                                p.setTakenStatus(true);
                                p.printTakenOK();
                                Inventory.getBag().add(p);

                            }
                            else Output.printDoneAlready();
                    }
                }
                if (itemFound2==false) Output.printCantDo();
            }
        }
        if (itemFound1==false) Output.printNoItem();
    }

    @Override
    public String getStringCommand()
    {
        return "take";
    }

}
