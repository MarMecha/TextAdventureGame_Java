package moves;

import Convo.Output;

import Interfaces.InterfaceKillable;
import Interfaces.InterfaceVerbsWithNoun;
import Interfaces.InterfaceWords;
import OtherCommands.ApplyCommands;
import OtherCommands.Initialization;

public class KillCommand implements InterfaceVerbsWithNoun {
    private static boolean enemyFound1,enemyFound2;

    public KillCommand(InterfaceWords w)
    {
        w.addWord(getStringCommand());
    }

    @Override
    public void doCommand()
    {
        enemyFound1 = false;
        enemyFound2 = false;
        for (String x : Initialization.currentRoom.getIncludedChar())
        {
            if (x.toLowerCase().contains(ApplyCommands.getSecondCommand().toLowerCase()))
            {
                enemyFound1=true;
                for (InterfaceKillable p : Initialization.getKillableChar())
                {
                    if ( p.getKIllableStringChar().toLowerCase().contains(ApplyCommands.getSecondCommand().toLowerCase()) )
                    {
                        enemyFound2 = true;

                        if (p.hasKilled()==false)
                        {
                            p.getKilledStatus(true);
                            p.printKilled();
                        }
                    }
                }
                if (enemyFound2==false) Output.printCantDo();
            }
        }
        if (enemyFound1==false) Output.printCantDo();
    }

    @Override
    public String getStringCommand()
    {
        return "kill";
    }

}