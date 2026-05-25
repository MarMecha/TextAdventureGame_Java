package moves;

import Convo.Output;
import Interfaces.InterfaceOpenable;
import Interfaces.InterfaceVerbsWithNoun;
import Interfaces.InterfaceWords;
import OtherCommands.ApplyCommands;
import OtherCommands.Initialization;

public class OpenCommand implements InterfaceVerbsWithNoun
{
    private static boolean itemFound1,itemFound2;

    public OpenCommand(InterfaceWords w)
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
                for (InterfaceOpenable p : Initialization.getOpenableItems())
                {
                    if ( p.getOpenableStringItem().toLowerCase().contains(ApplyCommands.getSecondCommand().toLowerCase()) )
                    {
                        itemFound2 = true;
                            if (p.isOpened()==false)
                            {
                                p.setOpenStatus(true);
                                p.printOpenOk();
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
        return "open";
    }
}
