package directions;

import Convo.Output;
import Interfaces.InterfaceDirections;
import Interfaces.InterfaceWords;
import OtherCommands.CheckStages;
import OtherCommands.Initialization;

public class EastDirection implements InterfaceDirections
{
    public EastDirection(InterfaceWords w)
    {
        w.addWord(getStringItem());
    }

    @Override
    public void checkDirections()
    {
        if (Initialization.currentRoom.getStagesArray()[1] == null)
        {
            Output.printNoExit();
            CheckStages.setPrintD(false);
        }
        else
        {
            Initialization.currentRoom = Initialization.currentRoom.getStagesArray()[1];
            CheckStages.setPrintD(true);
        }
    }

    @Override
    public String getStringItem()
    {
        return "east";
    }

}
