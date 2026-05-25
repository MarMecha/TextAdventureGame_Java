package directions;

import Convo.Output;
import Interfaces.InterfaceDirections;
import Interfaces.InterfaceWords;
import OtherCommands.CheckStages;
import OtherCommands.Initialization;

public class WestDirection implements InterfaceDirections
{
    public WestDirection(InterfaceWords w)
    {
        w.addWord(getStringItem());
    }

    @Override
    public void checkDirections()
    {
        if (Initialization.currentRoom.getStagesArray()[3] == null)
        {
            Output.printNoExit();//διαλογος
            CheckStages.setPrintD(false);

        }
        else
        {
            Initialization.currentRoom = Initialization.currentRoom.getStagesArray()[3];
            CheckStages.setPrintD(true);
        }
    }

    @Override
    public String getStringItem()
    {
        return "west";
    }

}