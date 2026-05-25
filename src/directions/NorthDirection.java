package directions;

import Convo.Output;
import Interfaces.InterfaceDirections;
import Interfaces.InterfaceWords;
import OtherCommands.CheckStages;
import OtherCommands.Initialization;

public class NorthDirection implements InterfaceDirections
{
    public NorthDirection(InterfaceWords w)
    {
        w.addWord(getStringItem());
    }

    @Override
    public void checkDirections()
    {
        if (Initialization.currentRoom.getStagesArray()[0] == null)
        {
            Output.printNoExit();//διαλογος
            CheckStages.setPrintD(false);
        }
        else
        {
            Initialization.currentRoom = Initialization.currentRoom.getStagesArray()[0];
            CheckStages.setPrintD(true);
        }
    }

    @Override
    public String getStringItem()
    {
        return "north";
    }
}
