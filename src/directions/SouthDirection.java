package directions;

import Convo.Output;
import Interfaces.InterfaceDirections;
import Interfaces.InterfaceWords;
import OtherCommands.CheckStages;
import OtherCommands.Initialization;

public class SouthDirection implements InterfaceDirections
{
    public SouthDirection(InterfaceWords w)
    {
        w.addWord(getStringItem());
    }

    @Override
    public void checkDirections()
    {
        if (Initialization.currentRoom.getStagesArray()[2] == null)
        {
            Output.printNoExit();
            CheckStages.setPrintD(false);
        }
        else
        {
            Initialization.currentRoom = Initialization.currentRoom.getStagesArray()[2];
            CheckStages.setPrintD(true);
        }
    }

    @Override
    public String getStringItem()
    {
        return "south";
    }

}
