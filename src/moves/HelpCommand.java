package moves;

import Convo.Output;
import Interfaces.InterfaceOneWords;
import Interfaces.InterfaceWords;
import java.util.ArrayList;
import java.util.List;

public class HelpCommand implements InterfaceOneWords
{
    private static List<String> helpArray = new ArrayList<>();

     public HelpCommand(InterfaceWords w)
    {
        w.addWord(getStringCommand());
    }

    @Override
    public void doCommand()
    {
        Output.printHelp();
    }
    @Override
    public String getStringCommand()
    {
        return "help";
    }

    public static List<String> getHelpArray()
    {
        return helpArray;
    }
}
