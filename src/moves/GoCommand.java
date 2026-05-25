package moves;

import OtherCommands.ApplyCommands;
import Interfaces.InterfaceVerbsWithNoun;
import Interfaces.InterfaceWords;
import OtherCommands.CheckStages;

public class GoCommand implements InterfaceVerbsWithNoun //λαμβανει την εντολεο απο to IVerbsWithNoun κ φιλτραρει την κινηση
{
    public GoCommand(InterfaceWords w) // εντολει κινησης
    {
        w.addWord(getStringCommand());
    }

    @Override
    public void doCommand()    //εντολη πραξεις
    {
        CheckStages.checkHall(ApplyCommands.getSecondCommand());
    }

    @Override
    public String getStringCommand()
    {
        return "go";
    }
}
