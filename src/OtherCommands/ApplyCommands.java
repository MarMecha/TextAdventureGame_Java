package OtherCommands;

import Interfaces.InterfaceOneWords;
import Interfaces.InterfaceVerbsWithNoun;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
public class ApplyCommands {

    private static boolean specialWord;
    private static String firstCommand,secondCommand;
    private static int i;
    private static final List<InterfaceVerbsWithNoun> verbsWithNoun = Arrays.asList(GameObjects.go,
                                                                                    GameObjects.open,
                                                                                    GameObjects.take,
                                                                                    GameObjects.talk,
                                                                                    GameObjects.kill);
                                                                                    
    private static List<InterfaceOneWords> oneWords = Arrays.asList(GameObjects.save,
                                                                    GameObjects.help,
                                                                    GameObjects.bag,
                                                                    GameObjects.exit,
                                                                    GameObjects.look);

    public static void applyCommands(String[] command) throws IOException {
        specialWord=true;
        i=1;
        outerloop:
        while (i<=command.length)
        {
            firstCommand=command[0];

            for (InterfaceVerbsWithNoun p : verbsWithNoun)
            {
                if (firstCommand.equalsIgnoreCase(p.getStringCommand()))
                {
                    specialWord=false;
                    secondCommand=command[1];
                    Save.saveCommand(firstCommand+" "+secondCommand);
                    p.doCommand();
                    break outerloop;
                }
            }

            for (InterfaceOneWords p : oneWords)
            {
                if (firstCommand.equalsIgnoreCase(p.getStringCommand()))
                {
                    specialWord=false;
                    if (!firstCommand.equalsIgnoreCase("save")) Save.saveCommand(firstCommand);
                    p.doCommand();
                }
            }
            i++;
        }
        if (specialWord==true) Save.saveCommand(firstCommand);
    }


    public static String getFirstCommand()
    {
        return firstCommand;
    }

    public static String getSecondCommand()
    {
        return secondCommand;
    }

}
