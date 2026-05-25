package moves;

import Convo.Output;
import Interfaces.InterfaceTalkable;
import Interfaces.InterfaceVerbsWithNoun;
import Interfaces.InterfaceWords;
import OtherCommands.ApplyCommands;
import OtherCommands.Initialization;

public class TalkCommand implements InterfaceVerbsWithNoun
{
    private static boolean charFound1,charFound2;

    public TalkCommand(InterfaceWords w)
    {
        w.addWord(getStringCommand());
    }

    @Override
    public void doCommand()
    {
        charFound1 = false;
        charFound2 = false;
        for (String x : Initialization.currentRoom.getIncludedChar())
        {
            if (x.toLowerCase().contains(ApplyCommands.getSecondCommand().toLowerCase()))
            {
                charFound1=true;
                for (InterfaceTalkable p : Initialization.getTalkableChar())
                {
                    if ( p.getTalkableStringChar().toLowerCase().contains(ApplyCommands.getSecondCommand().toLowerCase()) )
                    {
                        charFound2 = true;

                        if (p.hasTalked()==false)
                        {
                            p.getTalkedStatus(true);
                            p.printTalked();
                        }
                    }
                }
                if (charFound2==false) Output.printCantDo();
            }
        }
        if (charFound1==false) Output.printCantTalk();
    }

    @Override
    public String getStringCommand()
    {
        return "talk";
    }

}
