package moves;

import Interfaces.InterfaceOneWords;
import Interfaces.InterfaceWords;
import OtherCommands.Save;

import java.util.Scanner;

public class QuitCommand implements InterfaceOneWords
{
    private static Scanner s = new Scanner(System.in);
    private static boolean exitGame=false;
    private static String answer;

    public QuitCommand(InterfaceWords w)
    {
        w.addWord(getStringCommand());
    }

    @Override
    public void doCommand()
    {
        Save.clearTempFile();
        if (quitQuestion())
        {
            setExitGame(true);
        }
    }

    @Override
    public String getStringCommand()
    {
        return "quit";
    }


    public static void setExitGame(boolean exitGame)
    {
        QuitCommand.exitGame = exitGame;
    }

    public static boolean isExitGame()
    {
        return exitGame;
    }

    public static boolean quitQuestion()
    {
        boolean quit;
        System.out.println("Quit game? 'y/n'");
        do
        {
            answer = s.nextLine();
        }while( (answer.equalsIgnoreCase("y") || answer.equalsIgnoreCase("n")) ==false);
        if (answer.equalsIgnoreCase("y"))
        {
            quit=true;
        }
        else
        {
            quit=false;
        }
        return quit;
    }

}