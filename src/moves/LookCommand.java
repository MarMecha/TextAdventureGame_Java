package moves;

import Interfaces.InterfaceOneWords;
import Interfaces.InterfaceWords;
import OtherCommands.Initialization;
import OtherCommands.PlayerSetUp;

public class LookCommand implements InterfaceOneWords
{
    public LookCommand(InterfaceWords w)
    {
        w.addWord(getStringCommand());
    }

    @Override
    public void doCommand()
    {
        Initialization.currentRoom.printDescription();
        PlayerSetUp.printStatus();
    }

    @Override
    public String getStringCommand()
    {
        return "look";
    }
}
