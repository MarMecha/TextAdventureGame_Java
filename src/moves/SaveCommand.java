package moves;

import OtherCommands.Save;
import Convo.Output;
import Interfaces.InterfaceOneWords;
import Interfaces.InterfaceWords;

public class SaveCommand implements InterfaceOneWords
{
    public SaveCommand(InterfaceWords w)
    {
        w.addWord(getStringCommand());
    }

    @Override
    public void doCommand()
    {
        Save.clearSaveFile();
        Save.saveGame();
        Output.printGameSaved();
    }
    @Override
    public String getStringCommand()
    {
        return "save";
    }
}