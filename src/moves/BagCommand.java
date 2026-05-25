package moves;

import Convo.Output;
import Interfaces.InterfaceOneWords;
import Interfaces.InterfaceWords;

public class BagCommand implements InterfaceOneWords
{
    public BagCommand(InterfaceWords w)
    {
        w.addWord(getStringCommand());
    }

    @Override
    public void doCommand()
    {
        Output.printAllBagItems();
    }

    @Override
    public String getStringCommand()
    {
        return "bag";
    }

}
